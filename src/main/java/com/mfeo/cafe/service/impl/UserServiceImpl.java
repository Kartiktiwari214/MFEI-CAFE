package com.mfeo.cafe.service.impl;

import com.mfeo.cafe.dto.RegistrationRequest;
import com.mfeo.cafe.entity.User;
import com.mfeo.cafe.exception.ResourceNotFoundException;
import com.mfeo.cafe.repository.UserRepository;
import com.mfeo.cafe.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public User registerCustomer(RegistrationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Registration details are required.");
        }

        String normalizedEmail = request.getEmail().trim().toLowerCase();
        String normalizedMobile = normalizeMobileNumber(request.getMobileNumber());

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and confirm password do not match.");
        }
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new IllegalArgumentException("An account with this email address already exists.");
        }
        if (userRepository.existsByMobileNumber(normalizedMobile)) {
            throw new IllegalArgumentException("An account with this mobile number already exists.");
        }

        User user = new User(
                request.getFullName().trim(),
                normalizedMobile,
                normalizedEmail,
                passwordEncoder.encode(request.getPassword())
        );
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByEmailOrMobile(String identifier) {
        if (identifier == null || identifier.isBlank()) {
            return Optional.empty();
        }
        String trimmed = identifier.trim();
        if (trimmed.contains("@")) {
            return userRepository.findByEmailIgnoreCase(trimmed.toLowerCase());
        }
        String normalizedMobile = normalizeMobileNumber(trimmed);
        return userRepository.findByEmailIgnoreCaseOrMobileNumber(trimmed.toLowerCase(), normalizedMobile);
    }

    @Override
    @Transactional(readOnly = true)
    public User getByEmailOrMobileOrThrow(String identifier) {
        return findByEmailOrMobile(identifier)
                .orElseThrow(() -> new ResourceNotFoundException("Customer account not found."));
    }

    @Override
    public String normalizeMobileNumber(String rawMobile) {
        if (rawMobile == null) {
            return "";
        }
        String digits = rawMobile.replaceAll("[^0-9]", "");
        if (digits.length() == 12 && digits.startsWith("91")) {
            return digits.substring(2);
        }
        if (digits.length() == 11 && digits.startsWith("0")) {
            return digits.substring(1);
        }
        return digits;
    }
}
