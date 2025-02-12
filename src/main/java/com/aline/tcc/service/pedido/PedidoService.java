package com.aline.tcc.service.pedido;

import com.aline.tcc.domain.dto.internal.OrderRegistrationRequest;
import com.aline.tcc.domain.entity.Pedido;

public interface PedidoService {
    void cadastrar(OrderRegistrationRequest pedido);

    Pedido findById(Long id);

    String teste();
}
