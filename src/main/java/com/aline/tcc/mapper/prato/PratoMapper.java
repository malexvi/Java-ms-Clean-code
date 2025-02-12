package com.aline.tcc.mapper.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import com.aline.tcc.domain.entity.Prato;

import static com.aline.tcc.util.Utils.normalizar;

public class PratoMapper {


    public static Prato toPrato(CriarPratoRequest request) {
        return Prato.builder()
                .name(normalizar(request.getName()))
                .description(request.getDescription())
                .price(request.getPrice())
                .disponivel(request.isDisponivel())
                .categoria(request.getCategoria())
                .build();
    }
}
