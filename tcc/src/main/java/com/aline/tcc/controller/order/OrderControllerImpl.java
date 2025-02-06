package com.aline.tcc.controller.order;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.service.order.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class OrderControllerImpl {

    private final OrderService orderService;

    @GetMapping("/teste")
    public String teste(UserRegistrationRequest request) {
        return orderService.teste();
    }
}
