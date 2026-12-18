package org.example.exception;

public class InvalidNumberRecordException extends NumberProcessingException {

    public InvalidNumberRecordException(String message) {
        super(message);
    }

    public InvalidNumberRecordException(String message, Throwable cause) {
        super(message, cause);
    }
}
