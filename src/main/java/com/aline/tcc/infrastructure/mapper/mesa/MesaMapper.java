package com.aline.tcc.infrastructure.mapper.mesa;

import static com.aline.tcc.infrastructure.mapper.pedido.PedidoMapper.toPedidoMesa;

import com.aline.tcc.application.dto.internal.*;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.ItemPedido;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import java.util.List;
import java.util.stream.Collectors;

public class MesaMapper {

    public static Mesa toMesa(MesaPedidoRegistrationRequest mesaRequest, Atendente atendente) {
        Mesa mesa = Mesa.builder().identificador(mesaRequest.getIdentificador()).build();

        List<Pedido> pedidos = mesaRequest.getPedidos().stream()
                .map(pedidoRequest -> toPedidoMesa(pedidoRequest, mesa, atendente))
                .collect(Collectors.toList());

        mesa.setPedidos(pedidos);
        return mesa;
    }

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
