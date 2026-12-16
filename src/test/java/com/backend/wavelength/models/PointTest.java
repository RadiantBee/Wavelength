package com.backend.wavelength.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PointTest {

    @Test
    void storesCoordinatesAndUnit() {
        Point p = new Point(1.5, -2.5, Unit.VOLT);

        assertEquals(1.5, p.getX());
        assertEquals(-2.5, p.getY());
        assertSame(Unit.VOLT, p.getUnit());
    }

    @Test
    void nullUnitIsRejected() {
        assertThrows(NullPointerException.class, () -> new Point(0.0, 0.0, null));
    }
}