package com.clean.tcc.application.dto.internal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MesaPatchRequest {

    @Schema(description = "Identificador único da mesa", example = "MESA001")
    @NotBlank(message = "O identificador da mesa é obrigatório")
    private String identificador;
}
