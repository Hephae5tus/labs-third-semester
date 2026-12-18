package org.example.exception;

public class NumberFileNotFoundException extends NumberProcessingException {

    public NumberFileNotFoundException(String path) {
        super("Number file not found: " + path);
    }

    public NumberFileNotFoundException(String path, Throwable cause) {
        super("Number file not found: " + path, cause);
    }
}
