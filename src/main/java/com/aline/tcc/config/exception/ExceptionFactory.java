package com.aline.tcc.config.exception;

import static com.aline.tcc.config.exception.ErrorMessages.*;

import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.config.exception.util.MessageSourceAcessorLocal;
import org.springframework.context.support.MessageSourceAccessor;

public class ExceptionFactory {

    private static final MessageSourceAccessor messageSourceAccessor = new MessageSourceAcessorLocal();

    private ExceptionFactory() {}

    public static ResourceNotFoundException resourceNotFoundException() {
        String title = messageSourceAccessor.getMessage(ERROR_RESOURCE_NOT_FOUND_TITLE);
        String detail = messageSourceAccessor.getMessage(ERROR_RESOURCE_NOT_FOUND_DETAIL);
        return new ResourceNotFoundException(title, detail);
    }

    public static EntityAlreadyExistsException entityAlreadyExistsException(String identifier) {
        String title = messageSourceAccessor.getMessage(ERROR_RESOURCE_ALREADY_EXISTS_TITLE, new Object[] {identifier});
        String detail =
                messageSourceAccessor.getMessage(ERROR_RESOURCE_ALREADY_EXISTS_DETAIL, new Object[] {identifier});

        return new EntityAlreadyExistsException(title, detail);
    }

    public static EntityAlreadyExistsException jaExistemPratosAtivosNaMesaException(String identificador) {
        String title = messageSourceAccessor.getMessage(
                ERROR_MESA_JA_EXISTE_COM_PEDIDOS_ATIVOS_TITLE, new Object[] {identificador});
        String detail = messageSourceAccessor.getMessage(
                ERROR_MESA_JA_EXISTE_COM_PEDIDOS_ATIVOS_DETAIL, new Object[] {identificador});

        return new EntityAlreadyExistsException(title, detail);
    }
}
