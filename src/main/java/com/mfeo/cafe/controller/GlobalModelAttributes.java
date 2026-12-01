package com.mfeo.cafe.controller;

import com.mfeo.cafe.config.CustomUserPrincipal;
import com.mfeo.cafe.config.RestaurantProperties;
import com.mfeo.cafe.config.SecurityConfig;
import com.mfeo.cafe.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributes {

    private final CartService cartService;
    private final RestaurantProperties restaurantProperties;

    public GlobalModelAttributes(CartService cartService, RestaurantProperties restaurantProperties) {
        this.cartService = cartService;
        this.restaurantProperties = restaurantProperties;
    }

    @ModelAttribute
    public void populateGlobalModel(Model model,
                                    HttpServletRequest request,
                                    Authentication authentication) {
        model.addAttribute("restaurant", restaurantProperties);
        model.addAttribute("currentPath", request.getRequestURI());

        HttpSession session = request.getSession(false);
        int cartCount = (session != null) ? cartService.getTotalItemCount(session) : 0;
        model.addAttribute("cartCount", cartCount);

        boolean authenticated = authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
        model.addAttribute("isAuthenticated", authenticated);

        if (authenticated && authentication.getPrincipal() instanceof CustomUserPrincipal principal) {
            model.addAttribute("currentUserName", principal.getFullName());
            model.addAttribute("currentUserMobile", principal.getMobileNumber());
        } else if (authenticated) {
            model.addAttribute("currentUserName", authentication.getName());
            model.addAttribute("currentUserMobile", "");
        }

        if (session != null) {
            Object flashMsg = session.getAttribute(SecurityConfig.SESSION_LOGIN_FLASH_MESSAGE);
            if (flashMsg instanceof String msg) {
                model.addAttribute("loginCartMessage", msg);
                session.removeAttribute(SecurityConfig.SESSION_LOGIN_FLASH_MESSAGE);
            }
        }
    }
}
