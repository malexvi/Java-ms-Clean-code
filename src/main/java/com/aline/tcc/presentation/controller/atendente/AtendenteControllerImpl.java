package com.aline.tcc.presentation.controller.atendente;

import com.aline.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteService;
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
