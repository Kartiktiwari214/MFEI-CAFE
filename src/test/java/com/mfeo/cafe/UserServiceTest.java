package com.mfeo.cafe;

import com.mfeo.cafe.dto.RegistrationRequest;
import com.mfeo.cafe.entity.User;
import com.mfeo.cafe.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void registersCustomerWithBCryptAndPreventsDuplicates() {
        RegistrationRequest req = new RegistrationRequest();
        req.setFullName("Priya Patel");
        req.setMobileNumber("+91 9826012345");
        req.setEmail("Priya.Patel@example.com");
        req.setPassword("secret123");
        req.setConfirmPassword("secret123");

        User saved = userService.registerCustomer(req);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("priya.patel@example.com");
        assertThat(saved.getMobileNumber()).isEqualTo("9826012345");
        assertThat(passwordEncoder.matches("secret123", saved.getPassword())).isTrue();

        assertThat(userService.findByEmailOrMobile("9826012345")).isPresent();
        assertThat(userService.findByEmailOrMobile("priya.patel@example.com")).isPresent();

        RegistrationRequest duplicateEmail = new RegistrationRequest();
        duplicateEmail.setFullName("Another User");
        duplicateEmail.setMobileNumber("9826099999");
        duplicateEmail.setEmail("priya.patel@example.com");
        duplicateEmail.setPassword("secret123");
        duplicateEmail.setConfirmPassword("secret123");

        assertThatThrownBy(() -> userService.registerCustomer(duplicateEmail))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("email");

        RegistrationRequest duplicateMobile = new RegistrationRequest();
        duplicateMobile.setFullName("Another User");
        duplicateMobile.setMobileNumber("9826012345");
        duplicateMobile.setEmail("different@example.com");
        duplicateMobile.setPassword("secret123");
        duplicateMobile.setConfirmPassword("secret123");

        assertThatThrownBy(() -> userService.registerCustomer(duplicateMobile))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("mobile");
    }
}
