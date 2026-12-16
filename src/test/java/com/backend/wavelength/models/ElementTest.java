package com.backend.wavelength.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElementTest {

    @Test
    void defaultConstructorLeavesFieldsNull() {
        Element e = new Element();

        assertNull(e.getIdEl());
        assertNull(e.getNameEl());
        assertNull(e.getSizeEl());
    }

    @Test
    void constructorStoresValues() {
        Element e = new Element(5L, "name", 42);

        assertEquals(5L, e.getIdEl());
        assertEquals("name", e.getNameEl());
        assertEquals(42, e.getSizeEl());
    }

    @Test
    void settersChangeValues() {
        Element e = new Element();

        e.setIdEl(9L);
        e.setNameEl("x");
        e.setSizeEl(1);

        assertEquals(9L, e.getIdEl());
        assertEquals("x", e.getNameEl());
        assertEquals(1, e.getSizeEl());
    }
}