package com.aline.tcc.controller.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.service.user.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UserControllerImpl implements UserController{

    private final UserService userService;

    @Override
    public void registerUser(UserRegistrationRequest request) {
        userService.registerUser(request);
    }
}
