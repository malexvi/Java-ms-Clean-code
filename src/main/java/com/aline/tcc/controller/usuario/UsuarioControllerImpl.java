package com.aline.tcc.controller.usuario;

import static com.aline.tcc.config.doc.SwaggerRef.INTERNAL_SERVER_ERROR;
import static com.aline.tcc.constants.SwaggerConstants.BAD_REQUEST_REGISTER_USER_ERROR;

import com.aline.tcc.domain.dto.errors.ErrorResponse;
import com.aline.tcc.domain.dto.errors.ValidationErrorResponse;
import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.service.usuario.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UsuarioControllerImpl implements UsuarioController {

    private final UsuarioService usuarioService;

    @Operation(
            summary = "Cria um novo usuário",
            description = "Registra um novo usuário",
            responses = {
                @ApiResponse(
                        description = "Validation error",
                        responseCode = "400",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ValidationErrorResponse.class),
                                        examples =
                                                @ExampleObject(
                                                        name = "invalid_arguments",
                                                        ref = BAD_REQUEST_REGISTER_USER_ERROR))),
                @ApiResponse(
                        description = "Internal server error",
                        responseCode = "500",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ErrorResponse.class),
                                        examples =
                                                @ExampleObject(
                                                        name = "internal_server_error",
                                                        ref = INTERNAL_SERVER_ERROR)))
            })
    @Override
    public void registerUser(UserRegistrationRequest request) {
        usuarioService.registerUser(request);
    }
}
