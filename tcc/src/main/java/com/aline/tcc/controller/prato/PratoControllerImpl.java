package com.aline.tcc.controller.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.service.prato.PratoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PratoControllerImpl implements PratoController {

    private final PratoService pratoService;

    @Override
    public void salvarPrato(CriarPratoRequest request) {
        pratoService.save(request);
    }
}
