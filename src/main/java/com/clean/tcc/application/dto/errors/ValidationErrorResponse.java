package com.clean.tcc.application.dto.errors;

import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ValidationErrorResponse extends ErrorResponse {

    private Map<String, String> errors = new HashMap<>();

    public ValidationErrorResponse(String title, String detail, Map<String, String> errors) {
        super(title, detail);
        this.errors = errors;
    }
}
