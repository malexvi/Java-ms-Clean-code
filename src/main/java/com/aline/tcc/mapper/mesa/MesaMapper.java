package com.aline.tcc.mapper.mesa;

import static com.aline.tcc.mapper.pedido.PedidoMapper.toPedidoMesa;

import com.aline.tcc.domain.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Usuario;
import java.util.List;
import java.util.stream.Collectors;

public class MesaMapper {

    public static Mesa toMesa(MesaPedidoRegistrationRequest mesaRequest, Usuario usuario) {
        Mesa mesa = Mesa.builder().identificador(mesaRequest.getIdentificador()).build();

        List<Pedido> pedidos = mesaRequest.getPedidos().stream()
                .map(pedidoRequest -> toPedidoMesa(pedidoRequest, mesa, usuario))
                .collect(Collectors.toList());

        mesa.setPedidos(pedidos);
        return mesa;
    }
}
