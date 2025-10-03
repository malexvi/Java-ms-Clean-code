package com.clean.tcc.presentation.controller.atendente;

import com.clean.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.clean.tcc.application.service.atendente.AtendenteService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AtendenteControllerImpl implements AtendenteController {

    private final AtendenteService atendenteService;

    @Override
    public void registrarAtendente(AtendenteRegistrationRequest request) {
        atendenteService.salvarAtendente(request);
    }
}
