package edu.bbte.idde.snim2308.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class NoTokenException extends RuntimeException {
    public NoTokenException(String message) {
        super(message);
    }
}
