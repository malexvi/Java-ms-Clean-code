package com.aline.tcc.presentation.controller.mesa;

import static com.aline.tcc.config.constants.PathConstants.MESA;
import static com.aline.tcc.config.constants.SwaggerConstants.*;
import static com.aline.tcc.config.doc.SwaggerRef.INTERNAL_SERVER_ERROR;

import com.aline.tcc.application.dto.errors.ErrorResponse;
import com.aline.tcc.application.dto.errors.ValidationErrorResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoGetResponse;
import com.aline.tcc.application.dto.internal.MesaPedidoRegistrationRequest;
import com.aline.tcc.application.dto.internal.MesaRegistrationRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Mesas")
@RequestMapping(
        value = MESA,
        produces = {MediaType.APPLICATION_JSON_VALUE})
public interface MesaController {

    @Operation(
            summary = "Apagar uma mesa",
            description = "Apagar uma mesa",
            responses = {
                @ApiResponse(description = "No content", responseCode = "204"),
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
    @DeleteMapping("/{mesaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void apagarMesa(@PathVariable("mesaId") Long mesaId);

    @Operation(
            summary = "Criar uma nova mesa",
            description = "Registrar uma nova mesa",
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
    void criarMesa(@RequestBody @Valid MesaRegistrationRequest request);

    @Operation(
            summary = "Atualizar uma mesa",
            description = "Atualizar uma mesa",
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
    @PatchMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void atualizarMesa(@RequestBody @Valid MesaRegistrationRequest request);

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
    @PostMapping("/pedido")
    @ResponseStatus(HttpStatus.CREATED)
    void criarPedidoPorMesa(@Valid @RequestBody MesaPedidoRegistrationRequest request);

    @Operation(
            summary = "Obter todos os pedidos de uma mesa",
            description = "Obter todos os pedidos de uma mesa",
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
    @GetMapping("/{mesaId}")
    @ResponseStatus(HttpStatus.OK)
    MesaPedidoGetResponse obterTodosPedidosPorMesa(@PathVariable Long mesaId);
}
