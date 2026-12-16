package com.backend.wavelength.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UnitTest {

    @Test
    void noneHasEmptyUnitAndPrefix() {
        assertEquals("", Unit.NONE.getUnit());
        assertEquals("", Unit.NONE.getPrefix());
    }

    @Test
    void millisecondIsAMilliPrefixedSecond() {
        assertEquals("s", Unit.MILLISECOND.getUnit());
        assertEquals("m", Unit.MILLISECOND.getPrefix());
    }

    @Test
    void celsiusUsesTheDegreeSign() {
        assertEquals("\u00B0C", Unit.CELSIUS.getUnit());
        assertEquals("", Unit.CELSIUS.getPrefix());
    }

    @Test
    void everyUnitHasNonNullUnitAndPrefix() {
        for (Unit u : Unit.values()) {
            assertNotNull(u.getUnit(), u.name());
            assertNotNull(u.getPrefix(), u.name());
        }
    }
}