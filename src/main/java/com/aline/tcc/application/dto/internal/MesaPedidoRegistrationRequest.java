package com.aline.tcc.application.dto.internal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MesaPedidoRegistrationRequest {

    @Schema(description = "Id único da mesa", example = "1")
    @NotNull(message = "O id da mesa é obrigatório")
    private Long mesaId;

    @Schema(description = "Lista de pedidos associados à mesa")
    @Valid
    List<PedidoRegistrationRequest> pedidos;
}
