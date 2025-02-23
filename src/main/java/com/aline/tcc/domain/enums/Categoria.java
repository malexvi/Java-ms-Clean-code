package com.aline.tcc.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import lombok.Getter;

@Getter
public enum Categoria {
    ENTRADA("ENTRADA"),
    PRINCIPAL("PRATO_PRINCIPAL"),
    ACOMPANHAMENTO("ACOMPANHAMENTO"),
    SOBREMESA("SOBREMESA"),
    BEBIDA("BEBIDA");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

    @JsonCreator
    public static Categoria fromString(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            return null;
        }
        for (Categoria categoria : Categoria.values()) {
            if (categoria.getDescricao().equalsIgnoreCase(descricao.trim())) {
                return categoria;
            }
        }
        return null;
    }
}
