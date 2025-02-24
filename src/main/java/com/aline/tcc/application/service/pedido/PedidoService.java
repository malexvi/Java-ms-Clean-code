package com.aline.tcc.application.service.pedido;

import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.dto.internal.ResumoPedidosResponse;
import java.util.List;

public interface PedidoService {
    void criarPedido(CriarPedidoRequest criarPedidoRequest);

    List<ResumoPedidosResponse> resumoDeProdutosDoDia();
}
