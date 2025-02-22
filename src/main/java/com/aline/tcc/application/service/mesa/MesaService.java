package com.aline.tcc.application.service.mesa;

import com.aline.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;

public interface MesaService {

    void criarNovaMesa(MesaRegistrationRequest request);

    void atualizarMesa(Long id, MesaRegistrationRequest request);

    void apagarMesa(Long mesaId);

    MesaPedidoGetResponse obterTodosPedidosPorMesa(Long mesaId);
}
