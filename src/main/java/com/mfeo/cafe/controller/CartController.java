package com.mfeo.cafe.controller;

import com.mfeo.cafe.config.CustomUserPrincipal;
import com.mfeo.cafe.dto.CartItemDTO;
import com.mfeo.cafe.dto.OrderReviewDTO;
import com.mfeo.cafe.dto.WhatsAppOrderDTO;
import com.mfeo.cafe.entity.User;
import com.mfeo.cafe.service.CartService;
import com.mfeo.cafe.service.UserService;
import com.mfeo.cafe.service.WhatsAppService;
import com.mfeo.cafe.util.PriceFormatter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Controller
public class CartController {

    private final CartService cartService;
    private final UserService userService;
    private final WhatsAppService whatsAppService;

    public CartController(CartService cartService,
                          UserService userService,
                          WhatsAppService whatsAppService) {
        this.cartService = cartService;
        this.userService = userService;
        this.whatsAppService = whatsAppService;
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        List<CartItemDTO> items = cartService.getCartItems(session);
        BigDecimal grandTotal = cartService.getGrandTotal(session);
        int totalItems = cartService.getTotalItemCount(session);

        model.addAttribute("cartItems", items);
        model.addAttribute("totalItems", totalItems);
        model.addAttribute("grandTotal", grandTotal);
        model.addAttribute("formattedGrandTotal", PriceFormatter.formatInr(grandTotal));
        return "cart";
    }

    @PostMapping("/cart/add")
    public Object addToCart(@RequestParam("foodId") Long foodId,
                            @RequestParam(name = "quantity", defaultValue = "1") int quantity,
                            @RequestParam(name = "returnUrl", defaultValue = "/menu") String returnUrl,
                            HttpServletRequest request,
                            Authentication authentication,
                            RedirectAttributes redirectAttributes) {
        boolean isAjax = "XMLHttpRequest".equalsIgnoreCase(request.getHeader("X-Requested-With"));
        HttpSession session = request.getSession(true);

        if (!isUserAuthenticated(authentication)) {
            cartService.savePendingCartItem(session, foodId, quantity, returnUrl);
            if (isAjax) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                        "authenticated", false,
                        "redirectUrl", request.getContextPath() + "/login?cartPending=true",
                        "message", "Please log in or register to add items to your cart."
                ));
            }
            return "redirect:/login?cartPending=true";
        }

        CartItemDTO added = cartService.addItem(session, foodId, quantity);
        int totalCount = cartService.getTotalItemCount(session);
        BigDecimal grandTotal = cartService.getGrandTotal(session);

        if (isAjax) {
            return ResponseEntity.ok(Map.of(
                    "authenticated", true,
                    "foodName", added.getFoodName(),
                    "itemQuantity", added.getQuantity(),
                    "cartCount", totalCount,
                    "formattedGrandTotal", PriceFormatter.formatInr(grandTotal),
                    "message", added.getFoodName() + " added to your cart."
            ));
        }

        redirectAttributes.addFlashAttribute("cartSuccess", added.getFoodName() + " added to your cart.");
        return "redirect:" + sanitizeRedirect(returnUrl);
    }

    @GetMapping("/cart/count")
    @ResponseBody
    public Map<String, Object> cartCount(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        int count = (session != null) ? cartService.getTotalItemCount(session) : 0;
        return Map.of("cartCount", count);
    }

    @PostMapping("/cart/update")
    public String updateQuantity(@RequestParam("foodId") Long foodId,
                                 @RequestParam("quantity") int quantity,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        cartService.updateQuantity(session, foodId, quantity);
        redirectAttributes.addFlashAttribute("cartSuccess", "Cart updated.");
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String removeItem(@RequestParam("foodId") Long foodId,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {
        cartService.removeItem(session, foodId);
        redirectAttributes.addFlashAttribute("cartSuccess", "Item removed from cart.");
        return "redirect:/cart";
    }

    @PostMapping("/cart/clear")
    public String clearCart(HttpSession session, RedirectAttributes redirectAttributes) {
        cartService.clearCart(session);
        redirectAttributes.addFlashAttribute("cartSuccess", "Cart cleared.");
        return "redirect:/cart";
    }

    @GetMapping("/order-review")
    public String orderReview(HttpSession session,
                              Authentication authentication,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (cartService.isEmpty(session)) {
            redirectAttributes.addFlashAttribute("cartWarning", "Your cart is empty. Please add food items first.");
            return "redirect:/cart";
        }

        User customer = resolveCurrentUser(authentication);
        OrderReviewDTO orderReview = cartService.buildOrderReview(session, customer);
        WhatsAppOrderDTO whatsAppOrder = whatsAppService.createWhatsAppOrder(orderReview);

        model.addAttribute("orderReview", orderReview);
        model.addAttribute("whatsAppOrder", whatsAppOrder);
        return "order-review";
    }

    @PostMapping("/order/whatsapp")
    public String redirectToWhatsApp(HttpSession session,
                                     Authentication authentication,
                                     RedirectAttributes redirectAttributes) {
        if (cartService.isEmpty(session)) {
            redirectAttributes.addFlashAttribute("cartWarning", "Your cart is empty.");
            return "redirect:/cart";
        }

        User customer = resolveCurrentUser(authentication);
        OrderReviewDTO orderReview = cartService.buildOrderReview(session, customer);
        WhatsAppOrderDTO whatsAppOrder = whatsAppService.createWhatsAppOrder(orderReview);
        return "redirect:" + whatsAppOrder.getRedirectUrl();
    }

    private boolean isUserAuthenticated(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }

    private User resolveCurrentUser(Authentication authentication) {
        if (authentication.getPrincipal() instanceof CustomUserPrincipal principal) {
            return userService.getByEmailOrMobileOrThrow(principal.getEmail());
        }
        return userService.getByEmailOrMobileOrThrow(authentication.getName());
    }

    private String sanitizeRedirect(String returnUrl) {
        if (returnUrl == null || returnUrl.isBlank() || !returnUrl.startsWith("/") || returnUrl.startsWith("//")) {
            return "/menu";
        }
        return returnUrl;
    }
}
