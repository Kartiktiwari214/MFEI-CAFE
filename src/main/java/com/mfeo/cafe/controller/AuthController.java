package com.mfeo.cafe.controller;

import com.mfeo.cafe.config.CustomUserPrincipal;
import com.mfeo.cafe.dto.LoginRequest;
import com.mfeo.cafe.dto.RegistrationRequest;
import com.mfeo.cafe.entity.User;
import com.mfeo.cafe.service.CartService;
import com.mfeo.cafe.service.UserService;
import com.mfeo.cafe.service.impl.CartServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class AuthController {

    private final UserService userService;
    private final CartService cartService;
    private final SecurityContextRepository securityContextRepository;

    public AuthController(UserService userService,
                          CartService cartService,
                          SecurityContextRepository securityContextRepository) {
        this.userService = userService;
        this.cartService = cartService;
        this.securityContextRepository = securityContextRepository;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(name = "error", required = false) String error,
                            @RequestParam(name = "logout", required = false) String logout,
                            @RequestParam(name = "cartPending", required = false) String cartPending,
                            HttpServletRequest request,
                            Authentication authentication,
                            Model model) {
        if (isAuthenticated(authentication)) {
            return "redirect:/menu";
        }

        if (!model.containsAttribute("loginRequest")) {
            model.addAttribute("loginRequest", new LoginRequest());
        }

        HttpSession session = request.getSession(false);
        boolean hasPendingItem = "true".equals(cartPending)
                || (session != null && session.getAttribute(CartServiceImpl.PENDING_FOOD_ID_KEY) != null);

        model.addAttribute("loginError", error != null);
        model.addAttribute("logoutSuccess", logout != null);
        model.addAttribute("cartPending", hasPendingItem);
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(HttpServletRequest request,
                               Authentication authentication,
                               Model model) {
        if (isAuthenticated(authentication)) {
            return "redirect:/menu";
        }

        if (!model.containsAttribute("registrationRequest")) {
            model.addAttribute("registrationRequest", new RegistrationRequest());
        }

        HttpSession session = request.getSession(false);
        boolean hasPendingItem = session != null && session.getAttribute(CartServiceImpl.PENDING_FOOD_ID_KEY) != null;
        model.addAttribute("cartPending", hasPendingItem);
        return "register";
    }

    @PostMapping("/register")
    public String registerCustomer(@Valid @ModelAttribute("registrationRequest") RegistrationRequest registrationRequest,
                                   BindingResult bindingResult,
                                   HttpServletRequest request,
                                   HttpServletResponse response,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        if (!bindingResult.hasErrors()
                && !registrationRequest.getPassword().equals(registrationRequest.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "password.mismatch", "Passwords do not match.");
        }

        if (bindingResult.hasErrors()) {
            HttpSession existingSession = request.getSession(false);
            boolean hasPendingItem = existingSession != null
                    && existingSession.getAttribute(CartServiceImpl.PENDING_FOOD_ID_KEY) != null;
            model.addAttribute("cartPending", hasPendingItem);
            return "register";
        }

        try {
            User registeredUser = userService.registerCustomer(registrationRequest);
            authenticateNewUser(registeredUser, request, response);

            HttpSession session = request.getSession(true);
            Optional<String> addedFood = cartService.applyPendingCartItemIfPresent(session);
            if (addedFood.isPresent()) {
                String returnUrl = cartService.consumePendingReturnUrl(session);
                redirectAttributes.addFlashAttribute(
                        "cartSuccess",
                        "Welcome, " + registeredUser.getFullName() + "! \"" + addedFood.get() + "\" has been added to your cart."
                );
                return "redirect:" + returnUrl;
            }

            redirectAttributes.addFlashAttribute(
                    "cartSuccess",
                    "Welcome to MFEO Cafe & Restaurant, " + registeredUser.getFullName() + "! You are now signed in."
            );
            return "redirect:/menu";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("registrationError", ex.getMessage());
            HttpSession existingSession = request.getSession(false);
            boolean hasPendingItem = existingSession != null
                    && existingSession.getAttribute(CartServiceImpl.PENDING_FOOD_ID_KEY) != null;
            model.addAttribute("cartPending", hasPendingItem);
            return "register";
        }
    }

    private void authenticateNewUser(User user, HttpServletRequest request, HttpServletResponse response) {
        CustomUserPrincipal principal = new CustomUserPrincipal(user);
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                principal,
                null,
                principal.getAuthorities()
        );
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authToken);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, request, response);
    }

    private boolean isAuthenticated(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }
}
