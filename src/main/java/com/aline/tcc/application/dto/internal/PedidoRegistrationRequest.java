package com.aline.tcc.application.dto.internal;

import com.aline.tcc.domain.enums.Status;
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
    private List<CriarPratoRequest> pratos;
}
