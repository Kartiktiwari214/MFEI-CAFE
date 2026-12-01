package com.mfeo.cafe.service;

import com.mfeo.cafe.dto.RegistrationRequest;
import com.mfeo.cafe.entity.User;

import java.util.Optional;

public interface UserService {

    User registerCustomer(RegistrationRequest request);

    Optional<User> findByEmailOrMobile(String identifier);

    User getByEmailOrMobileOrThrow(String identifier);

    String normalizeMobileNumber(String rawMobile);
}
