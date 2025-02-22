package com.aline.tcc.application.dto.internal;

import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.entity.ItemPedido;
import com.aline.tcc.domain.entity.Mesa;
import com.aline.tcc.domain.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Builder
@AllArgsConstructor
@Getter
@Setter
public class CriarPedidoRequest {

    @Schema(description = "ID da mesa", example = "1")
    @NotBlank(message = "O ID da mesa é obrigatório.")
    private Long mesaId;

    @Schema(description = "Status do pedido", example = "PENDENTE")
    @Enumerated(EnumType.STRING)
    @NotNull(message = "O Status é obrigatório.")
    private Status status;

    private String observacoes;

    @Schema(description = "Lista de IDs dos itens do pedido", example = "[1, 2, 3]")
    @NotEmpty(message = "A lista de pratos não pode estar vazia.")
    @Size(min = 1, message = "É necessário informar ao menos um prato no pedido.")
    @Valid
    private List<@NotNull(message = "O ID do prato não pode ser nulo.") Long> itens;

}
