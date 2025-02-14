package com.aline.tcc.controller.usuario;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.service.usuario.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UsuarioControllerImpl implements UsuarioController {

    private final UsuarioService usuarioService;

    @Override
    public void registerUser(UserRegistrationRequest request) {
        usuarioService.registerUser(request);
    }
}
