package com.aline.tcc.mapper.prato;

import static com.aline.tcc.util.Utils.normalizar;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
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

    public static Prato toPratoMesa(CriarPratoRequest pratoRequest, Pedido pedido) {
        return Prato.builder()
                .name(pratoRequest.getName())
                .description(pratoRequest.getDescription())
                .preco(pratoRequest.getPrice())
                .disponivel(pratoRequest.isDisponivel())
                .categoria(pratoRequest.getCategoria())
                .pedido(pedido)
                .build();
    }
}
