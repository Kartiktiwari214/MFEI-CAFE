package com.mfeo.cafe.config;

import com.mfeo.cafe.entity.User;
import com.mfeo.cafe.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    public CustomUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String identifier) throws UsernameNotFoundException {
        User user = userService.findByEmailOrMobile(identifier)
                .orElseThrow(() -> new UsernameNotFoundException("Invalid email/mobile number or password."));
        return new CustomUserPrincipal(user);
    }
}
