package org.example.service;

import org.example.functional.MyFunction;
import org.example.functional.MyPredicate;

import java.util.function.Function;
import java.util.function.Predicate;

public class TernaryOperatorService {

    /**
     * Task 19 — custom functional interfaces.
     */
    public <T, R> MyFunction<T, R> ternaryOperatorCustom(
            MyPredicate<? super T> condition,
            MyFunction<? super T, ? extends R> ifTrue,
            MyFunction<? super T, ? extends R> ifFalse) {
        return value -> condition.test(value) ? ifTrue.apply(value) : ifFalse.apply(value);
    }

    /**
     * Task 19 — java.util.function Predicate + Function.
     */
    public <T, R> Function<T, R> ternaryOperatorBuiltin(
            Predicate<? super T> condition,
            Function<? super T, ? extends R> ifTrue,
            Function<? super T, ? extends R> ifFalse) {
        return value -> condition.test(value) ? ifTrue.apply(value) : ifFalse.apply(value);
    }
}
