package com.clean.tcc.config.exception.exeptions;

import com.clean.tcc.config.exception.CustomHttpException;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@EqualsAndHashCode(callSuper = true)
@Getter
public class EntityAlreadyExistsException extends CustomHttpException {

    public EntityAlreadyExistsException(String title, String detail) {
        super(title, detail, HttpStatus.CONFLICT);
    }
}
