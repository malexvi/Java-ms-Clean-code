package com.aline.tcc.application.dto.internal;

import com.aline.tcc.domain.enums.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CriarPratoRequest {

    @Schema(description = "Nome do prato", example = "Milho assado")
    @NotBlank(message = "O nome do prato é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome do prato deve ter entre 3 e 100 caracteres.")
    private String name;

    @Schema(description = "Descrição detalhada do prato", example = "Milho assado na brasa com manteiga de ervas.")
    @NotBlank(message = "A descrição do prato é obrigatória.")
    @Size(min = 10, max = 255, message = "A descrição deve ter entre 10 e 255 caracteres.")
    private String description;

    @Schema(description = "Preço do prato", example = "15.99")
    @NotNull(message = "O preço do prato é obrigatório.")
    @Positive(message = "O preço deve ser maior que zero.")
    private Double price;

    @Schema(description = "Disponibilidade do prato", example = "true")
    private boolean disponivel = true;

    @Schema(description = "Categoria do prato", example = "ENTRADA")
    @Enumerated(EnumType.STRING)
    @NotNull(message = "A categoria do prato é obrigatória.")
    private Categoria categoria;
}
