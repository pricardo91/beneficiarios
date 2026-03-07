package com.ekan.beneficiarios.handler;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class APIException extends RuntimeException {

    private final HttpStatus httpStatus;
    private final String description;

    protected APIException(HttpStatus statusException, String message, String description, Exception e) {
        super(message, e);
        this.httpStatus = statusException;
        this.description = description;
    }
}
