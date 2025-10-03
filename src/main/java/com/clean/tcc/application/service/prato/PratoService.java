package com.clean.tcc.application.service.prato;

import com.clean.tcc.application.dto.internal.CriarPratoRequest;
import java.util.List;

public interface PratoService {

    void salvar(CriarPratoRequest request);

    void salvarTodosPratos(List<CriarPratoRequest> requests);

    void editarPrato(Long id, CriarPratoRequest request);

    void desativarPrato(Long id);

    void deletarPrato(Long pratoId);
}
