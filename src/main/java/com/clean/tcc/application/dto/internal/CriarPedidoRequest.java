package com.clean.tcc.application.dto.internal;

import com.clean.tcc.domain.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import java.util.List;
import lombok.*;

@Builder
@AllArgsConstructor
@Getter
@Setter
public class CriarPedidoRequest {

    @Schema(description = "ID da mesa", example = "1")
    @NotNull(message = "O ID da mesa é obrigatório.")
    @Positive(message = "O ID da mesa deve ser um número positivo.")
    private Long mesaId;

    @Schema(description = "Status do pedido", example = "PENDENTE")
    @Enumerated(EnumType.STRING)
    @NotNull(message = "O Status é obrigatório.")
    private Status status;

    private String observacoes;

    @Schema(description = "Lista de IDs dos itens do pedido", example = "[1, 2, 3]")
    @NotEmpty(message = "A lista de pratos não pode estar vazia.")
    @Size(min = 1, message = "É necessário informar ao menos um prato no pedido.")
    private List<@NotNull(message = "O ID do prato não pode ser nulo.") Long> itens;
}
