package com.aline.tcc.service.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.User;

public interface UserService {

    void registerUser(UserRegistrationRequest request);

    User getUserByEmail(String email);
}