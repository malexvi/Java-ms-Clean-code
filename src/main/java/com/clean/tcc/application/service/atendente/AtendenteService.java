package com.clean.tcc.application.service.atendente;

import com.clean.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.clean.tcc.domain.entity.Atendente;

public interface AtendenteService {

    void salvarAtendente(AtendenteRegistrationRequest request);

    Atendente getUserByEmail(String email);

    Atendente encontraUsuarioPelaAutenticacao();
}
