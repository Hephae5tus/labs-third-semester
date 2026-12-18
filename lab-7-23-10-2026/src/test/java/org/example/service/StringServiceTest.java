package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StringServiceTest {

    private final StringService service = new StringService();

    @Test
    void reverseCustom() {
        assertEquals("adbmaL", service.reverseCustom("Lambda"));
        assertEquals("", service.reverseCustom(""));
        assertNull(service.reverseCustom(null));
    }

    @Test
    void reverseBuiltinMatchesCustom() {
        assertEquals(service.reverseCustom("Functional"), service.reverseBuiltin("Functional"));
    }
}
