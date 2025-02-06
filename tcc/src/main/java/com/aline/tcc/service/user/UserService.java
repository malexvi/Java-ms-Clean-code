package com.aline.tcc.service.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;

public interface UserService {

    void registerUser(@Valid @RequestBody UserRegistrationRequest request);
}