package com.aline.tcc.infrastructure.mapper.usuario;

import com.aline.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.aline.tcc.domain.entity.Atendente;

public class UsuarioMapper {

    public static Atendente toUser(AtendenteRegistrationRequest request) {
        return Atendente.builder()
                .email(request.getEmail())
                .senha(request.getPassword())
                .build();
    }
}
