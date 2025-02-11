package com.aline.tcc.controller.user;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import static com.aline.tcc.constants.PathConstants.USER;

@RequestMapping(
        value = USER,
        produces = {MediaType.APPLICATION_JSON_VALUE}
)
public interface UserController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void registerUser(@Valid @RequestBody UserRegistrationRequest request);
}