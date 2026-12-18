package org.example.exception;

public class NumberOutOfRangeException extends NumberProcessingException {

    public NumberOutOfRangeException(String rawValue, double value) {
        super("Number out of allowed range: raw='" + rawValue + "', value=" + value
                + ", allowed=[" + (-Double.MAX_VALUE) + "; " + Double.MAX_VALUE + "] excluding NaN/Infinity");
    }
}
