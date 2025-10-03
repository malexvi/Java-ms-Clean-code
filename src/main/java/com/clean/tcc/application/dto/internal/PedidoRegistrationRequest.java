package com.clean.tcc.application.dto.internal;

import com.clean.tcc.domain.enums.Status;
import jakarta.validation.Valid;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class PedidoRegistrationRequest {

    private Status status;

    private String observacoes;

    @Valid
    private List<Long> pratosIds;
}
