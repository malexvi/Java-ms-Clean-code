package com.aline.tcc.domain.dto.internal;

import com.aline.tcc.domain.entity.Prato;
import com.aline.tcc.domain.enums.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class PedidoRegistrationRequest {

    @Schema(description = "ID do usuário que está fazendo o pedido", example = "1")
    @NotNull(message = "O ID do usuário é obrigatório")
    private Long userId;

    @Schema(description = "Status atual do pedido", example = "EM_ANDAMENTO")
    @NotNull(message = "O status do pedido é obrigatório")
    private Status status;

    @Schema(description = "Observações adicionais sobre o pedido", example = "Sem cebola, por favor.")
    private String observacoes;

    @Schema(description = "Lista de pratos incluídos no pedido")
    @NotNull(message = "A lista de pratos não pode ser nula")
    private List<Prato> pratos;
}
