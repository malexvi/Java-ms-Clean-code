package com.aline.tcc.presentation.controller.pedido;

import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.service.mesa.MesaService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
// @PreAuthorize("hasRole('user')")
public class PedidoControllerImpl implements PedidoController {

    private final MesaService mesaService;

    @Override
    public void criarPedidoPorMesa(MesaPedidoRegistrationRequest request) {
        mesaService.cadastrar(request);
    }
}
