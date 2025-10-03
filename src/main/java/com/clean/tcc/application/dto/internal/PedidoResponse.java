package com.clean.tcc.application.dto.internal;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor // Vamos validar isso juntos
public class PedidoResponse {

    @Schema(description = "ID do pedido", example = "123")
    private Long id;

    @Schema(description = "Status do pedido", example = "FINALIZADO")
    private String status;

    @Schema(description = "Preço total do pedido", example = "45.75")
    private Double precoTotal;

    @Schema(description = "Observações adicionais sobre o pedido", example = "Entregar sem atraso")
    private String observacoes;

    @Schema(description = "Mapa de pratos e seus respectivos preços", example = "{'Pizza': 30.0, 'Refrigerante': 5.75}")
    private Map<String, Double> pratos;
}
