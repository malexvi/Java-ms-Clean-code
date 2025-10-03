package com.clean.tcc.infrastructure.mapper.usuario;

import com.clean.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.clean.tcc.domain.entity.Atendente;

public class UsuarioMapper {

    public static Atendente toUser(AtendenteRegistrationRequest request) {
        return Atendente.builder()
                .email(request.getEmail())
                .senha(request.getPassword())
                .build();
    }
}
