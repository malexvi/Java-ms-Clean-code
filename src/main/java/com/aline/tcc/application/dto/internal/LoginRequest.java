package com.aline.tcc.application.dto.internal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @Schema(description = "Endereço de e-mail do usuário", example = "usuario@example.com")
    @NotEmpty(message = "email cannot be empty")
    private String username;

    @Schema(description = "Senha do usuário", example = "senha123")
    @NotEmpty(message = "password cannot be empty")
    private String password;
}
