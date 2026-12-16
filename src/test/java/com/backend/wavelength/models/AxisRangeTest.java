package com.backend.wavelength.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AxisRangeTest {

    @Test
    void storesStartEndAndZoom() {
        AxisRange r = new AxisRange(1.0, 10.0, 2.0);

        assertEquals(1.0, r.getRangeStart());
        assertEquals(10.0, r.getRangeEnd());
        assertEquals(2.0, r.getZoom());
    }

    @Test
    void startEqualToEndIsAllowed() {
        assertDoesNotThrow(() -> new AxisRange(5.0, 5.0, 1.0));
    }

    @Test
    void startAfterEndIsRejected() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new AxisRange(10.0, 1.0, 1.0));

        assertEquals("Invalid axis range or zoom", ex.getMessage());
    }

    @Test
    void zeroOrNegativeZoomIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new AxisRange(0.0, 1.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new AxisRange(0.0, 1.0, -1.0));
    }

    @Test
    void nanAndInfiniteValuesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new AxisRange(Double.NaN, 1.0, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new AxisRange(0.0, Double.POSITIVE_INFINITY, 1.0));
        assertThrows(IllegalArgumentException.class, () -> new AxisRange(0.0, 1.0, Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new AxisRange(0.0, 1.0, Double.POSITIVE_INFINITY));
    }

    @Test
    void containsIncludesBothBoundaries() {
        AxisRange r = new AxisRange(1.0, 10.0, 1.0);

        assertTrue(r.contains(1.0));
        assertTrue(r.contains(5.0));
        assertTrue(r.contains(10.0));
    }

    @Test
    void containsIsFalseOutsideTheRangeAndForNaN() {
        AxisRange r = new AxisRange(1.0, 10.0, 1.0);

        assertFalse(r.contains(0.999));
        assertFalse(r.contains(10.001));
        assertFalse(r.contains(Double.NaN));
    }
}