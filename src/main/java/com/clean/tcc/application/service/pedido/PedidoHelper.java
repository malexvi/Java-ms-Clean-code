package com.clean.tcc.application.service.pedido;

import com.clean.tcc.config.exception.ExceptionFactory;
import com.clean.tcc.domain.entity.Pedido;
import com.clean.tcc.domain.enums.Status;
import com.clean.tcc.domain.repository.PedidoRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoHelper {

    private final PedidoRepository pedidoRepository;

    public void verificarPedidoAtivoNaMesa(String identificador) {
        List<Status> statusExcluidos = List.of(Status.CANCELADO, Status.CONCLUIDO);

        Optional<Pedido> pedido = pedidoRepository.encontraPorIdentificadorMesaEStatusNotIn(
                identificador, statusExcluidos, LocalDate.now());

        pedido.ifPresent(pedidoLocal -> {
            throw ExceptionFactory.jaExistemPratosAtivosNaMesaException(identificador);
        });
    }
}
