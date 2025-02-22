package com.aline.tcc.presentation.controller.pedido;

import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.service.pedido.PedidoService;

public class PedidoControllerImpl implements PedidoController {

    private PedidoService pedidoService;

    @Override
    public void criarPedido(CriarPedidoRequest criarPedidoRequest) {
        pedidoService.criarPedido(criarPedidoRequest);
    }
}
