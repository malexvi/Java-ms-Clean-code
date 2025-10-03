package com.clean.tcc.presentation.controller.prato;

import com.clean.tcc.application.dto.internal.CriarPratoRequest;
import com.clean.tcc.application.service.prato.PratoService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PratoControllerImpl implements PratoController {

    private final PratoService pratoService;

    @Override
    public void salvarPrato(CriarPratoRequest request) {
        pratoService.salvar(request);
    }

    @Override
    public void cadastrarVariosPratos(List<CriarPratoRequest> requests) {
        pratoService.salvarTodosPratos(requests);
    }

    @Override
    public void editarPrato(CriarPratoRequest request, Long pratoId) {
        pratoService.editarPrato(pratoId, request);
    }

    @Override
    public void desativarPrato(Long pratoId) {
        pratoService.desativarPrato(pratoId);
    }

    @Override
    public void deletarPrato(Long pratoId) {
        pratoService.deletarPrato(pratoId);
    }
}
