package com.aline.tcc.mapper.pedido;

import com.aline.tcc.domain.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.enums.Status;
import java.time.LocalDate;

public class PedidoMapper {

    public static Pedido toOrder(PedidoRegistrationRequest pedido) {
        return Pedido.builder()
                .dataPedido(LocalDate.now())
                .status(Status.EM_PREPARO)
                .observacoes(pedido.getObservacoes())
                .pratos(pedido.getPratos())
                .build();
    }
}
