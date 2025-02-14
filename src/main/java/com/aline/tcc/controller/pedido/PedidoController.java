package com.aline.tcc.controller.pedido;

import static com.aline.tcc.constants.PathConstants.ORDER;

import com.aline.tcc.domain.dto.internal.PedidoResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Tag(name = "Pedidos")
@RequestMapping(
        value = ORDER,
        produces = {MediaType.APPLICATION_JSON_VALUE})
public interface PedidoController {

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    List<PedidoResponse> getOrderById(@PathVariable("id") Long id);
}
