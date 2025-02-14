package com.aline.tcc.service.pedido;

import com.aline.tcc.domain.entity.Pedido;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PedidoHelper {

    public Double calcularValorTotal(Pedido pedido) {
        return pedido.getPratos().stream()
                .mapToDouble(item -> item.getPreco() + item.getPreco())
                .sum();
    }
}
