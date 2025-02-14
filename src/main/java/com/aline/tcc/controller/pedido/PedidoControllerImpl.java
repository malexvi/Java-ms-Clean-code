package com.aline.tcc.controller.pedido;

import com.aline.tcc.domain.dto.internal.PedidoResponse;
import com.aline.tcc.service.pedido.PedidoService;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
// @PreAuthorize("hasRole('user')")
public class PedidoControllerImpl implements PedidoController {

    private final PedidoService pedidoService;

    @Override
    public List<PedidoResponse> getOrderById(Long id) {
        return List.of();
    }
}
