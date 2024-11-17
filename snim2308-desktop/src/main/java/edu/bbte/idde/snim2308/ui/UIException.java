package edu.bbte.idde.snim2308.ui;

public class UIException extends RuntimeException {
    public UIException(String message, Throwable cause) {
        super(message, cause);
    }

    public UIException(String message) {
        super(message);
    }
}
