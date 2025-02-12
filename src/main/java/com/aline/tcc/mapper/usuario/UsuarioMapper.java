package com.aline.tcc.mapper.usuario;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.Usuario;

public class UsuarioMapper {

    public static Usuario toUser(UserRegistrationRequest request) {
        return Usuario.builder()
                .email(request.getEmail())
                .senha(request.getPassword())
                .build();
    }
}
