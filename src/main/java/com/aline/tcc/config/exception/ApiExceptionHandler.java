package com.aline.tcc.config.exception;

import static com.aline.tcc.config.exception.ErrorMessages.VALIDATION_ERROR_DETAIL;
import static com.aline.tcc.config.exception.ErrorMessages.VALIDATION_ERROR_TITLE;

import com.aline.tcc.application.dto.errors.ErrorResponse;
import com.aline.tcc.application.dto.errors.ValidationErrorResponse;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.InternalServerException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class ApiExceptionHandler {

    private final MessageSourceAccessor messageSourceAccessor;

    @ExceptionHandler(CustomHttpException.class)
    public ResponseEntity<ErrorResponse> handleCustomHttpException(CustomHttpException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getTitle(), ex.getDetail());
        return new ResponseEntity<>(errorResponse, ex.getHttpStatus());
    }

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ErrorResponse> handleInternalServerException(InternalServerException ex) {
        log.error("Exception: ", ex);
        String message = messageSourceAccessor.getMessage("Internal Server error");
        ErrorResponse errorResponse = new ErrorResponse(message, message);
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
        log.error(ex.getMessage());
        String title = ex.getTitle();
        String detail = ex.getDetail();
        ErrorResponse errorResponse = new ErrorResponse(title, detail);
        return new ResponseEntity<>(errorResponse, ex.getHttpStatus());
    }

    @ExceptionHandler(EntityAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleEntityAlreadyExistsException(EntityAlreadyExistsException ex) {
        log.error(ex.getMessage());
        String title = ex.getTitle();
        String detail = ex.getDetail();
        ErrorResponse errorResponse = new ErrorResponse(title, detail);
        return new ResponseEntity<>(errorResponse, ex.getHttpStatus());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception) {

        Map<String, String> validationErrors = new HashMap<>();
        List<ObjectError> validationErrorList = exception.getBindingResult().getAllErrors();

        for (ObjectError error : validationErrorList) {
            String fieldName = ((FieldError) error).getField();
            // Remover índices dos nomes dos atributos
            fieldName = fieldName.replaceAll("\\[\\d+\\]", "");
            String validationMessage = error.getDefaultMessage();
            validationErrors.put(fieldName, validationMessage);
        }

        var validationErrorResponse = new ValidationErrorResponse(
                messageSourceAccessor.getMessage(VALIDATION_ERROR_TITLE),
                messageSourceAccessor.getMessage(VALIDATION_ERROR_DETAIL),
                validationErrors);
        return new ResponseEntity<>(validationErrorResponse, HttpStatus.BAD_REQUEST);
    }
}
