package com.aline.tcc.application.service.mesa;

import com.aline.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;

public interface MesaService {

    void cadastrar(MesaPedidoRegistrationRequest request);

    void criarNovaMesa(MesaRegistrationRequest request);

    void atualizarMesa(MesaRegistrationRequest request);

    void apagarMesa(Long mesaId);

    MesaPedidoGetResponse obterTodosPedidosPorMesa(Long mesaId);
}
