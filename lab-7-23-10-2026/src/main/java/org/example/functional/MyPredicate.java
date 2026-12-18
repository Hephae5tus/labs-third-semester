package org.example.functional;

@FunctionalInterface
public interface MyPredicate<T> {

    boolean test(T value);
}
