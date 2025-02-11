package com.aline.tcc.domain.dto.internal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Builder
@Data
@AllArgsConstructor // Vamos validar isso juntos
public class OrderResponse {
    private Long id;
    private String status;
    private Double precoTotal;
    private String observacoes;
    private Map<String, Double> pratos;
}

class PratoNomeEPreco {
    private String name;
    private Double price;
}