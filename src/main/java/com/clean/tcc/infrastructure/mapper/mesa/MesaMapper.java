package com.clean.tcc.infrastructure.mapper.mesa;

import com.clean.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.clean.tcc.application.dto.internal.PedidoRegistrationResponse;
import com.clean.tcc.application.dto.internal.PratoPedidoGetResponse;
import com.clean.tcc.domain.entity.ItemPedido;
import com.clean.tcc.domain.entity.Mesa;
import com.clean.tcc.domain.entity.Pedido;
import java.util.stream.Collectors;

public class MesaMapper {

    public static MesaPedidoGetResponse toMesaGet(Mesa mesa) {
        return MesaPedidoGetResponse.builder()
                .identificador(mesa.getIdentificador())
                .pedidos(mesa.getPedidos().stream()
                        .map(MesaMapper::toPedidoGetResponse)
                        .collect(Collectors.toList()))
                .build();
    }

    public static PedidoRegistrationResponse toPedidoGetResponse(Pedido pedido) {
        return PedidoRegistrationResponse.builder()
                .status(pedido.getStatus())
                .observacoes(pedido.getObservacoes())
                .atendenteId(pedido.getAtendente().getId())
                .pratos(pedido.getItens().stream()
                        .map(MesaMapper::toCriarPratoRequest)
                        .collect(Collectors.toList()))
                .build();
    }

    public static PratoPedidoGetResponse toCriarPratoRequest(ItemPedido itemPedido) {
        return PratoPedidoGetResponse.builder()
                .name(itemPedido.getPrato().getName())
                .description(itemPedido.getPrato().getDescription())
                .price(itemPedido.getPrato().getPreco())
                .disponivel(itemPedido.getPrato().isDisponivel())
                .categoria(itemPedido.getPrato().getCategoria())
                .build();
    }
}
