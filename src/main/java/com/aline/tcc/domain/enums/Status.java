package com.aline.tcc.domain.enums;

import lombok.Getter;

@Getter
public enum Status {
    PENDENTE("PENDENTE"),
    EM_PREPARO("EM_PREPARO"),
    CONCLUIDO("CONCLUIDO"),
    CANCELADO("CANCELADO");

    private final String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }
}
