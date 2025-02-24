package com.aline.tcc.presentation.controller.pedido;

import static com.aline.tcc.config.constants.PathConstants.PEDIDO;
import static com.aline.tcc.config.constants.SwaggerConstants.*;
import static com.aline.tcc.config.doc.SwaggerRef.INTERNAL_SERVER_ERROR;

import com.aline.tcc.application.dto.errors.ErrorResponse;
import com.aline.tcc.application.dto.errors.ValidationErrorResponse;
import com.aline.tcc.application.dto.internal.CriarPedidoRequest;
import com.aline.tcc.application.dto.internal.ResumoPedidosResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Tag(name = "Pedidos")
@RequestMapping(
        value = PEDIDO,
        produces = {MediaType.APPLICATION_JSON_VALUE})
public interface PedidoController {

    @Operation(
            summary = "Gerar resumo dos pedidos",
            description = "Gerar resumo dos pedidos (APENAS ADMINISTRADORES PODEM ACESSAR ESTA ROTA)",
            responses = {
                @ApiResponse(
                        description = "Internal server error",
                        responseCode = "500",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ErrorResponse.class),
                                        examples =
                                                @ExampleObject(
                                                        name = "internal_server_error",
                                                        ref = INTERNAL_SERVER_ERROR))),
                @ApiResponse(
                        responseCode = "403",
                        description = "Forbidden - Insufficient permissions to perform this action",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ErrorResponse.class),
                                        examples = @ExampleObject(name = "forbiden_error", ref = FORBIDEN_ERROR))),
            })
    @PostMapping("/resumo")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    List<ResumoPedidosResponse> gerarResumoPedidos();

    @Operation(
            summary = "Criar um novo pedido",
            description = "Registrar um novo pedido",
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
                                                        ref = BAD_REQUEST_REGISTER_PRATO))),
                @ApiResponse(
                        description = "Internal server error",
                        responseCode = "500",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ErrorResponse.class),
                                        examples =
                                                @ExampleObject(
                                                        name = "internal_server_error",
                                                        ref = INTERNAL_SERVER_ERROR))),
                @ApiResponse(
                        responseCode = "403",
                        description = "Forbidden - Insufficient permissions to perform this action",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ErrorResponse.class),
                                        examples = @ExampleObject(name = "forbiden_error", ref = FORBIDEN_ERROR))),
                @ApiResponse(
                        responseCode = "409",
                        description = "Conflict - There is already a resource with this data",
                        content =
                                @Content(
                                        schema = @Schema(implementation = ErrorResponse.class),
                                        examples =
                                                @ExampleObject(
                                                        name = "conflict_error",
                                                        ref = CONFLICT_ENTITY_ALREADY_EXISTS_ERROR))),
            })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void criarPedido(@RequestBody @Valid CriarPedidoRequest criarPedidoRequest);
}
