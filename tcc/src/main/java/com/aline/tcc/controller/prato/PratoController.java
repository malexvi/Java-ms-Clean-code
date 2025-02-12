package com.aline.tcc.controller.prato;

import com.aline.tcc.domain.dto.internal.CriarPratoRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

import static com.aline.tcc.constants.PathConstants.PRATO;


@RequestMapping(
        value = PRATO,
        produces = {MediaType.APPLICATION_JSON_VALUE}
)
public interface PratoController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void salvarPrato(@RequestBody @Valid CriarPratoRequest request);
}
