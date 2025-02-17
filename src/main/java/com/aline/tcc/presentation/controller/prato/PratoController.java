package com.aline.tcc.presentation.controller.prato;

import static com.aline.tcc.config.constants.PathConstants.PRATO;
import static com.aline.tcc.config.constants.SwaggerConstants.*;
import static com.aline.tcc.config.doc.SwaggerRef.INTERNAL_SERVER_ERROR;

import com.aline.tcc.application.dto.errors.ErrorResponse;
import com.aline.tcc.application.dto.errors.ValidationErrorResponse;
import com.aline.tcc.application.dto.internal.CriarPratoRequest;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Tag(name = "Prato")
@RequestMapping(
        value = PRATO,
        produces = {MediaType.APPLICATION_JSON_VALUE})
public interface PratoController {

    @Operation(
            summary = "Criar um novo prato",
            description = "Registrar um novo prato",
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
    void salvarPrato(@RequestBody @Valid CriarPratoRequest request);

    @Operation(
            summary = "Criar vários pratos",
            description = "Registrar vários pratos em uma única chamada da api",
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
    @PostMapping("/batch")
    @ResponseStatus(HttpStatus.CREATED)
    void cadastrarVariosPratos(@RequestBody List<CriarPratoRequest> request);
}
