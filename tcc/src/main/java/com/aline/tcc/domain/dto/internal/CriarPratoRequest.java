package com.aline.tcc.domain.dto.internal;

import com.aline.tcc.domain.enums.Categoria;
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

    @NotBlank(message = "O nome do prato é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome do prato deve ter entre 3 e 100 caracteres.")
    private String name;

    @NotBlank(message = "A descrição do prato é obrigatória.")
    @Size(min = 10, max = 255, message = "A descrição deve ter entre 10 e 255 caracteres.")
    private String description;

    @NotNull(message = "O preço do prato é obrigatório.")
    @Positive(message = "O preço deve ser maior que zero.")
    private Double price;

    private boolean disponivel = true; // Por padrão, um prato pode estar disponível?

    @Enumerated(EnumType.STRING)
    @NotNull(message = "A categoria do prato é obrigatória.")
    private Categoria categoria;

}
