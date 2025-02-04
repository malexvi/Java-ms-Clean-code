package com.aline.tcc.service.order;

import com.aline.tcc.domain.dto.CreateOrderRequest;
import com.aline.tcc.domain.entity.Order;

import java.util.Optional;

public interface OrderService {
    void cadastrar(CreateOrderRequest pedido);

    Order findById(Long id);
}
