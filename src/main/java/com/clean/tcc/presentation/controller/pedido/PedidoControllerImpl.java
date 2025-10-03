package com.clean.tcc.presentation.controller.pedido;

import com.clean.tcc.application.dto.internal.CriarPedidoRequest;
import com.clean.tcc.application.dto.internal.ResumoPedidosResponse;
import com.clean.tcc.application.service.pedido.PedidoService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PedidoControllerImpl implements PedidoController {

    private final PedidoService pedidoService;

    @Override
    public List<ResumoPedidosResponse> gerarResumoPedidos() {
        return pedidoService.resumoDeProdutosDoDia();
    }

    @Override
    public void criarPedido(CriarPedidoRequest criarPedidoRequest) {
        pedidoService.criarPedido(criarPedidoRequest);
    }
}
