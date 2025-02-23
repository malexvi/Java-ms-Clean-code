package com.aline.tcc.presentation.controller.pedido;

import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.service.pedido.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PedidoControllerImpl implements PedidoController {

    private final PedidoService pedidoService;

    @Override
    public void criarPedido(CriarPedidoRequest criarPedidoRequest) {
        pedidoService.criarPedido(criarPedidoRequest);
    }
}
