package com.aline.tcc.controller.order;

import com.aline.tcc.domain.dto.internal.OrderResponse;
import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

import static com.aline.tcc.constants.PathConstants.ORDER;

@RequestMapping(
        value = ORDER,
        produces = {MediaType.APPLICATION_JSON_VALUE}
)
public interface OrderController {

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    List<OrderResponse> getOrderById(@PathVariable("id") Long id);

}
