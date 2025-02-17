package com.aline.tcc.infrastructure.mapper.pedido;

import static com.aline.tcc.infrastructure.mapper.prato.PratoMapper.toPratoMesa;

import com.aline.tcc.application.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Prato;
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

        List<Prato> pratos = pedidoRequest.getPratos().stream()
                .map(pratoRequest -> toPratoMesa(pratoRequest, pedido))
                .collect(Collectors.toList());

        pedido.setPratos(pratos);
        return pedido;
    }
}
