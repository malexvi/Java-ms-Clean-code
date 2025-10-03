package com.clean.tcc.application.service.pedido;

import com.clean.tcc.application.dto.internal.CriarPedidoRequest;
import com.clean.tcc.application.dto.internal.ResumoPedidosResponse;
import java.util.List;

public interface PedidoService {
    void criarPedido(CriarPedidoRequest criarPedidoRequest);

    List<ResumoPedidosResponse> resumoDeProdutosDoDia();
}
