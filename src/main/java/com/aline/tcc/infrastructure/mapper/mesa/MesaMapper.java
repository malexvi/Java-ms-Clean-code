package com.aline.tcc.infrastructure.mapper.mesa;

import static com.aline.tcc.infrastructure.mapper.pedido.PedidoMapper.toPedidoMesa;

import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Atendente;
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
}
