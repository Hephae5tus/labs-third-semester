package org.example.functional;

@FunctionalInterface
public interface MyFunction<T, R> {

    R apply(T value);
}
