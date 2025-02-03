package edu.bbte.idde.snim2308.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class NoMethod extends RuntimeException {
    public NoMethod(String message) {
        super(message);
    }
}
