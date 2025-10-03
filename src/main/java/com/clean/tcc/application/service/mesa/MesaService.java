package com.clean.tcc.application.service.mesa;

import com.clean.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.clean.tcc.application.dto.internal.MesaRegistrationRequest;

public interface MesaService {

    void criarNovaMesa(MesaRegistrationRequest request);

    void atualizarMesa(Long id, MesaRegistrationRequest request);

    void apagarMesa(Long mesaId);

    MesaPedidoGetResponse obterTodosPedidosPorMesa(Long mesaId);
}
