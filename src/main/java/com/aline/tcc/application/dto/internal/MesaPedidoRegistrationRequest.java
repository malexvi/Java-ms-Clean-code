package com.aline.tcc.application.dto.internal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
public class MesaPedidoRegistrationRequest {

    @Schema(description = "Identificador único da mesa", example = "MESA001")
    @NotBlank(message = "O identificador da mesa é obrigatório")
    private String identificador;

    @Schema(description = "Lista de pedidos associados à mesa")
    @Valid
    List<PedidoRegistrationRequest> pedidos;
}
