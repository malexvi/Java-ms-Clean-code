package com.aline.tcc.infrastructure.mapper.pedido;

import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.domain.entity.*;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PedidoMapper {

    public static Pedido toPedido(Mesa mesa, CriarPedidoRequest request, List<Prato> pratos, Atendente atendente) {
        Pedido pedido = Pedido.builder()
                .status(request.getStatus())
                .observacoes(request.getObservacoes())
                .dataPedido(LocalDate.now())
                .atendente(atendente)
                .mesa(mesa)
                .build();

        List<ItemPedido> itensPedido =
                pratos.stream().map(prato -> new ItemPedido(prato, 1, pedido)).collect(Collectors.toList());

        pedido.setItens(itensPedido);
        pedido.calcularPrecoTotal();

        return pedido;
    }
}
