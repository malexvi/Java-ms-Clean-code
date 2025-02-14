package com.aline.tcc.mapper.pedido;

import static com.aline.tcc.mapper.prato.PratoMapper.toPratoMesa;

import com.aline.tcc.domain.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.entity.Usuario;
import java.util.List;
import java.util.stream.Collectors;

public class PedidoMapper {

    public static Pedido toPedidoMesa(PedidoRegistrationRequest pedidoRequest, Mesa mesa, Usuario usuario) {
        Pedido pedido = Pedido.builder()
                .status(pedidoRequest.getStatus())
                .observacoes(pedidoRequest.getObservacoes())
                .mesa(mesa)
                .usuario(usuario)
                .build();

        List<Prato> pratos = pedidoRequest.getPratos().stream()
                .map(pratoRequest -> toPratoMesa(pratoRequest, pedido))
                .collect(Collectors.toList());

        pedido.setPratos(pratos);
        return pedido;
    }
}
