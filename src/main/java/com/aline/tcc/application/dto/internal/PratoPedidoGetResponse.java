package com.aline.tcc.application.dto.internal;

import com.aline.tcc.domain.enums.Categoria;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PratoPedidoGetResponse {

    private String name;

    private String description;

    private Double price;

    private boolean disponivel = true;

    private Categoria categoria;
}
