package com.aline.tcc.utils;

import com.aline.tcc.application.dto.internal.CriarPratoRequest;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.PedidoRegistrationRequest;
import com.aline.tcc.domain.enums.Categoria;
import com.aline.tcc.domain.enums.Status;
import java.util.List;

public class MesaBuilder {

    private MesaBuilder() {}

    public static MesaPedidoRegistrationRequest mesaRegistrationRequest() {
        return MesaPedidoRegistrationRequest.builder()
                .identificador("MESA-001")
                .pedidos(List.of(criarPedido()))
                .build();
    }

    private static PedidoRegistrationRequest criarPedido() {
        return PedidoRegistrationRequest.builder()
                .status(Status.PENDENTE)
                .observacoes("alguma_observação")
                .pratos(criarPratos())
                .build();
    }

    private static List<CriarPratoRequest> criarPratos() {
        return List.of(criarPrato("Carne", "Carne de boi"), criarPrato("Frango", "Frango assado"));
    }

    private static CriarPratoRequest criarPrato(String name, String description) {
        return CriarPratoRequest.builder()
                .name(name)
                .description(description)
                .price(10.0)
                .disponivel(true)
                .categoria(Categoria.SALGADO)
                .build();
    }
}
