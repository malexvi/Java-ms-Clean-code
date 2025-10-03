package com.clean.tcc.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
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

    @JsonCreator
    public static Status fromString(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            return null;
        }
        for (Status status : Status.values()) {
            if (status.getDescricao().equalsIgnoreCase(descricao.trim())) {
                return status;
            }
        }
        return null;
    }
}
