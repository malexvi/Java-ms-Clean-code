package com.aline.tcc.infrastructure.mapper.pedido;

import static com.aline.tcc.infrastructure.mapper.prato.PratoMapper.toItemPedidoMesa;

import com.aline.tcc.application.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.ItemPedido;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import java.util.List;
import java.util.stream.Collectors;

public class PedidoMapper {

    public static Pedido toPedidoMesa(PedidoRegistrationRequest pedidoRequest, Mesa mesa, Atendente atendente) {
        Pedido pedido = Pedido.builder()
                .status(pedidoRequest.getStatus())
                .observacoes(pedidoRequest.getObservacoes())
                .mesa(mesa)
                .atendente(atendente)
                .build();

        List<ItemPedido> itens = pedidoRequest.getPratos().stream()
                .map(pratoRequest -> toItemPedidoMesa(pratoRequest, pedido))
                .collect(Collectors.toList());

        pedido.setItens(itens);

        return pedido;
    }
}
