package com.aline.tcc.mapper.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.User;

public class UserMapper {

    public static User toUser(UserRegistrationRequest request) {
        return User.builder()
                .email(request.getEmail())
                .senha(request.getPassword())
                .build();
    }
}
