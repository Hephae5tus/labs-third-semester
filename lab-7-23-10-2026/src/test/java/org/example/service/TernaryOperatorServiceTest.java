package org.example.service;

import org.example.functional.MyFunction;
import org.junit.jupiter.api.Test;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TernaryOperatorServiceTest {

    private final TernaryOperatorService service = new TernaryOperatorService();

    @Test
    void customTernary() {
        MyFunction<Integer, String> fn = service.ternaryOperatorCustom(
                n -> n > 0,
                n -> "pos",
                n -> "non-pos"
        );

        assertEquals("pos", fn.apply(3));
        assertEquals("non-pos", fn.apply(-1));
    }

    @Test
    void builtinTernary() {
        Function<Integer, String> fn = service.ternaryOperatorBuiltin(
                n -> n > 0,
                n -> "pos",
                n -> "non-pos"
        );

        assertEquals("pos", fn.apply(3));
        assertEquals("non-pos", fn.apply(0));
    }
}
