package com.aline.tcc.controller.order;

import com.aline.tcc.domain.dto.internal.OrderResponse;
import com.aline.tcc.service.order.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
//@PreAuthorize("hasRole('user')")
public class OrderControllerImpl implements OrderController{

    private final OrderService orderService;

    @Override
    public List<OrderResponse> getOrderById(Long id) {
        return List.of();
    }
}
