package com.aline.tcc.controller.order;

import com.aline.tcc.domain.dto.internal.OrderResponse;
import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.service.order.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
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
