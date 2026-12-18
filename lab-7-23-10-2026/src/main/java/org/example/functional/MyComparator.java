package org.example.functional;

@FunctionalInterface
public interface MyComparator<T> {

    int compare(T left, T right);
}
