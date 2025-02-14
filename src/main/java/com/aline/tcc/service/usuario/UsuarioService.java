package com.aline.tcc.service.usuario;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.Usuario;

public interface UsuarioService {

    void registerUser(UserRegistrationRequest request);

    Usuario getUserByEmail(String email);

    Usuario encontraUsuarioPelaAutenticacao();
}
