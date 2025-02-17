package com.aline.tcc.application.dto.internal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MesaPedidoRegistrationRequest {

    @Schema(description = "Identificador único da mesa", example = "MESA001")
    @NotNull(message = "O identificador da mesa é obrigatório")
    private String identificador;

    @Schema(description = "Lista de pedidos associados à mesa")
    @NotNull(message = "A lista de pedidos não pode ser nula")
    List<PedidoRegistrationRequest> pedidos;
}
