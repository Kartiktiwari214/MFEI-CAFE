package com.mfeo.cafe.config;

import com.mfeo.cafe.service.CartService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

import java.io.IOException;
import java.util.Optional;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    public static final String SESSION_LOGIN_FLASH_MESSAGE = "MFEO_LOGIN_FLASH_MESSAGE";

    private final CustomUserDetailsService userDetailsService;
    private final CartService cartService;
    private final PasswordEncoder passwordEncoder;

    @Value("${mfeo.security.remember-me-key:mfeo-cafe-default-remember-me-secret-key}")
    private String rememberMeKey;

    @Value("${mfeo.security.remember-me-validity-seconds:2592000}")
    private int rememberMeValiditySeconds;

    public SecurityConfig(CustomUserDetailsService userDetailsService,
                          CartService cartService,
                          PasswordEncoder passwordEncoder) {
        this.userDetailsService = userDetailsService;
        this.cartService = cartService;
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        SavedRequestAwareAuthenticationSuccessHandler defaultHandler =
                new SavedRequestAwareAuthenticationSuccessHandler();
        defaultHandler.setDefaultTargetUrl("/menu");

        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request,
                                                HttpServletResponse response,
                                                Authentication authentication) throws IOException, ServletException {
                Optional<String> addedFood = cartService.applyPendingCartItemIfPresent(request.getSession());
                if (addedFood.isPresent()) {
                    String returnUrl = cartService.consumePendingReturnUrl(request.getSession());
                    request.getSession().setAttribute(
                            SESSION_LOGIN_FLASH_MESSAGE,
                            "Welcome back! \"" + addedFood.get() + "\" has been added to your cart."
                    );
                    response.sendRedirect(request.getContextPath() + returnUrl);
                    return;
                }
                defaultHandler.onAuthenticationSuccess(request, response, authentication);
            }
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authenticationProvider(authenticationProvider())
                .securityContext(context -> context.securityContextRepository(securityContextRepository()))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/menu",
                                "/menu/**",
                                "/category/**",
                                "/foods/**",
                                "/contact",
                                "/login",
                                "/register",
                                "/cart/add",
                                "/cart/count",
                                "/error",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/favicon.ico"
                        ).permitAll()
                        .requestMatchers("/cart/**", "/order-review/**", "/order/**").authenticated()
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("username")
                        .passwordParameter("password")
                        .successHandler(authenticationSuccessHandler())
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .rememberMe(remember -> remember
                        .key(rememberMeKey)
                        .rememberMeParameter("remember-me")
                        .rememberMeCookieName("mfeo-remember-me")
                        .tokenValiditySeconds(rememberMeValiditySeconds)
                        .userDetailsService(userDetailsService)
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID", "mfeo-remember-me")
                        .permitAll()
                );

        return http.build();
    }
}
