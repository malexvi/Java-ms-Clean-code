package com.aline.tcc.service.order;

import com.aline.tcc.domain.dto.internal.OrderRegistrationRequest;
import com.aline.tcc.domain.entity.Order;
import com.aline.tcc.exception.ExceptionFactory;
import com.aline.tcc.repository.order.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public void cadastrar(OrderRegistrationRequest pedido) {
       // var found = findById(pe)
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(ExceptionFactory::resourceNotFoundException);
    }
}
