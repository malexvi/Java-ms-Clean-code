package com.aline.tcc.domain.enums;

import lombok.Getter;
import lombok.Setter;

import lombok.Getter;

@Getter
public enum Status {
    PENDENTE("Pendente"),
    EM_PREPARO("Em Preparo"),
    CONCLUIDO("Concluído"),
    CANCELADO("Cancelado");

    private final String descricao;

    Status(String descricao) {
        this.descricao = descricao;
    }
}
