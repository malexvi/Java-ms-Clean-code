package com.aline.tcc.domain.enums;

import lombok.Getter;

@Getter
public enum Categoria {
    SALGADO("Salgado"),
    DOCE("Doce"),
    BEBIDA("Bebida");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

}
