package com.aline.tcc.mapper.order;

import com.aline.tcc.domain.dto.internal.OrderRegistrationRequest;
import com.aline.tcc.domain.entity.Order;
import com.aline.tcc.domain.enums.Status;

import java.time.LocalDate;

public class OrderMapper {

    public static Order toOrder(OrderRegistrationRequest pedido) {
        return Order.builder()
                .dataPedido(LocalDate.now())
                .status(Status.EM_PREPARO)
                .observacoes(pedido.getObservacoes())
                .pratos(pedido.getPratos())
                .build();
    }
}
