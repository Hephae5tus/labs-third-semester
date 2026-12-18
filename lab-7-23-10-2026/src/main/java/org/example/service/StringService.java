package org.example.service;

import org.example.functional.StringTransformer;

import java.util.function.UnaryOperator;

public class StringService {

    /**
     * Task 31 — custom functional interface + lambda.
     */
    public String reverseCustom(String input) {
        StringTransformer reverse = value -> {
            if (value == null) {
                return null;
            }
            return new StringBuilder(value).reverse().toString();
        };
        return reverse.transform(input);
    }

    /**
     * Task 31 — java.util.function.UnaryOperator + lambda.
     */
    public String reverseBuiltin(String input) {
        UnaryOperator<String> reverse = value -> {
            if (value == null) {
                return null;
            }
            return new StringBuilder(value).reverse().toString();
        };
        return reverse.apply(input);
    }
}
