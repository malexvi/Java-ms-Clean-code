package com.clean.tcc.utils;

import com.clean.tcc.application.dto.internal.CriarPratoRequest;
import com.clean.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.clean.tcc.application.dto.internal.PedidoRegistrationRequest;
import com.clean.tcc.domain.enums.Categoria;
import com.clean.tcc.domain.enums.Status;
import java.util.List;

public class MesaBuilder {

    private MesaBuilder() {}

    public static MesaPedidoRegistrationRequest mesaRegistrationRequest() {
        return MesaPedidoRegistrationRequest.builder()
                .mesaId(1L)
                .pedidos(List.of(criarPedido()))
                .build();
    }

    private static PedidoRegistrationRequest criarPedido() {
        return PedidoRegistrationRequest.builder()
                .status(Status.PENDENTE)
                .observacoes("alguma_observação")
                .pratosIds(List.of(1L, 2L))
                .build();
    }

    private static CriarPratoRequest criarPrato(String name, String description) {
        return CriarPratoRequest.builder()
                .name(name)
                .description(description)
                .price(10.0)
                .disponivel(true)
                .categoria(Categoria.PRINCIPAL)
                .build();
    }
}
