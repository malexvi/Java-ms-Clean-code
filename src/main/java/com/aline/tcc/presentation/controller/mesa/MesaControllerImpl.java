package com.aline.tcc.presentation.controller.mesa;

import com.aline.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;
import com.aline.tcc.application.service.mesa.MesaService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
// @PreAuthorize("hasRole('user')")
public class MesaControllerImpl implements MesaController {

    private final MesaService mesaService;

    @Override
    public void apagarMesa(Long mesaId) {
        mesaService.apagarMesa(mesaId);
    }

    @Override
    public void criarMesa(MesaRegistrationRequest request) {
        mesaService.criarNovaMesa(request);
    }

    @Override
    public void atualizarMesa(MesaRegistrationRequest request) {
        mesaService.atualizarMesa(request);
    }

    @Override
    public void criarPedidoPorMesa(MesaPedidoRegistrationRequest request) {
        mesaService.cadastrar(request);
    }

    @Override
    public MesaPedidoGetResponse obterTodosPedidosPorMesa(Long mesaId) {
        return mesaService.obterTodosPedidosPorMesa(mesaId);
    }
}
