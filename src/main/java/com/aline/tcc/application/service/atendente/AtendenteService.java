package com.aline.tcc.application.service.atendente;

import com.aline.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.aline.tcc.domain.entity.Atendente;

public interface AtendenteService {

    void salvarAtendente(AtendenteRegistrationRequest request);

    Atendente getUserByEmail(String email);

    Atendente encontraUsuarioPelaAutenticacao();
}
