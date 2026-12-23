package org.example.exception;

public class InvalidPlayerNameException extends RuntimeException {

    public InvalidPlayerNameException(String message) {
        super(message);
    }
}
