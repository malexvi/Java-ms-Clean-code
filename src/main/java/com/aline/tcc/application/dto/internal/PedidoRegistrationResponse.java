package com.aline.tcc.application.dto.internal;

import com.aline.tcc.domain.enums.Status;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class PedidoRegistrationResponse {

    private Status status;

    private String observacoes;

    private Long atendenteId;

    private List<PratoPedidoGetResponse> pratos;
}
