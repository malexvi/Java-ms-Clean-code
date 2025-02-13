package com.aline.tcc.service.pedido;

import com.aline.tcc.domain.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Pedido;

public interface PedidoService {
    void cadastrar(PedidoRegistrationRequest pedido);

    Pedido findById(Long id);

    String teste();
}
