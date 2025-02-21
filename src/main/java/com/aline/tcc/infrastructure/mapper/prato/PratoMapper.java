package com.aline.tcc.infrastructure.mapper.prato;

import static com.aline.tcc.application.util.Utils.normalizar;

import com.aline.tcc.application.dto.internal.CriarPratoRequest;
import com.aline.tcc.domain.entity.ItemPedido;
import com.aline.tcc.domain.entity.Pedido;
import com.aline.tcc.domain.entity.Prato;

public class PratoMapper {

    public static Prato toPrato(CriarPratoRequest request) {
        return Prato.builder()
                .name(normalizar(request.getName()))
                .description(request.getDescription())
                .preco(request.getPrice())
                .disponivel(request.isDisponivel())
                .categoria(request.getCategoria())
                .build();
    }

    public static Prato toPratoEditar(CriarPratoRequest request, Prato prato) {
        return Prato.builder()
                .id(prato.getId())
                .name(normalizar(request.getName()))
                .description(request.getDescription())
                .preco(request.getPrice())
                .disponivel(request.isDisponivel())
                .categoria(request.getCategoria())
                .build();
    }

    public static ItemPedido toItemPedidoMesa(CriarPratoRequest pratoRequest, Pedido pedido) {

        Prato prato = Prato.builder()
                .name(pratoRequest.getName())
                .description(pratoRequest.getDescription())
                .preco(pratoRequest.getPrice())
                .disponivel(pratoRequest.isDisponivel())
                .categoria(pratoRequest.getCategoria())
                .build();
        return new ItemPedido(prato, 1, pedido);
    }
}
