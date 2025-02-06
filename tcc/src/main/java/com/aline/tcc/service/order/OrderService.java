package com.aline.tcc.service.order;

import com.aline.tcc.domain.dto.internal.OrderRegistrationRequest;
import com.aline.tcc.domain.entity.Order;

public interface OrderService {
    void cadastrar(OrderRegistrationRequest pedido);

    Order findById(Long id);

    String teste();
}
