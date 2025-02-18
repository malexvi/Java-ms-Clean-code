package com.aline.tcc.application.dto.internal;

import com.aline.tcc.domain.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class PedidoRegistrationRequest {

    @Schema(description = "Status atual do pedido", example = "EM_ANDAMENTO")
    @NotNull(message = "O status do pedido é obrigatório")
    private Status status;

    @Schema(description = "Observações adicionais sobre o pedido", example = "Sem cebola, por favor.")
    @NotBlank(message = "Observação não deve estar em branco")
    private String observacoes;

    @Schema(description = "Lista de pratos incluídos no pedido")
    @NotBlank(message = "A lista de pratos não pode ser nula")
    @Valid
    private List<CriarPratoRequest> pratos;
}
