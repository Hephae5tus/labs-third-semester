package org.example.exception;

/**
 * Base checked-style runtime exception for locale number file processing.
 */
public class NumberProcessingException extends RuntimeException {

    public NumberProcessingException(String message) {
        super(message);
    }

    public NumberProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
