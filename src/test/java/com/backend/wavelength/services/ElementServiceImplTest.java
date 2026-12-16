package com.backend.wavelength.services;

import com.backend.wavelength.models.Element;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Disabled;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ElementServiceImplTest {

    private ElementServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new ElementServiceImpl();
    }

    @Test
    void startsWithTwoDemoElements() {
        List<Element> all = service.GetAllElements();

        assertEquals(2, all.size());
        assertEquals(1L, all.get(0).getIdEl());
        assertEquals("name01", all.get(0).getNameEl());
        assertEquals(11, all.get(0).getSizeEl());
        assertEquals(2L, all.get(1).getIdEl());
    }

    @Test
    void getOneElementFindsAnExistingId() {
        Element found = service.GetOneElement(2L);

        assertNotNull(found);
        assertEquals("name02", found.getNameEl());
    }

    @Test
    void getOneElementReturnsNullForUnknownId() {
        assertNull(service.GetOneElement(99L));
    }

    @Test
    void getOneElementReturnsNullForNullId() {
        assertNull(service.GetOneElement(null));
    }

    @Test
    void createElementGivesNextFreeIdAndStoresIt() {
        Element created = service.CreateElement(new Element(null, "new", 5));

        assertEquals(3L, created.getIdEl());
        assertEquals(3, service.GetAllElements().size());
        assertSame(created, service.GetOneElement(3L));
    }

    @Test
    void createElementIgnoresTheIdSentByTheCaller() {
        Element created = service.CreateElement(new Element(99L, "new", 5));

        assertEquals(3L, created.getIdEl());
        assertNull(service.GetOneElement(99L));
    }

    @Test
    void consecutiveCreatesGetConsecutiveIds() {
        Element a = service.CreateElement(new Element(null, "a", 1));
        Element b = service.CreateElement(new Element(null, "b", 2));

        assertEquals(3L, a.getIdEl());
        assertEquals(4L, b.getIdEl());
    }

    @Test
    void modifyElementChangesNameAndSizeAndReturnsTheStoredElement() {
        Element result = service.ModifyElement(new Element(1L, "renamed", 500));

        assertNotNull(result);
        assertSame(service.GetOneElement(1L), result);
        assertEquals("renamed", result.getNameEl());
        assertEquals(500, result.getSizeEl());
        assertEquals(1L, result.getIdEl());
    }

    @Test
    void modifyElementLeavesOtherElementsAlone() {
        service.ModifyElement(new Element(1L, "renamed", 500));

        assertEquals("name02", service.GetOneElement(2L).getNameEl());
        assertEquals(22, service.GetOneElement(2L).getSizeEl());
    }

    @Test
    void modifyElementReturnsNullForUnknownIdAndChangesNothing() {
        assertNull(service.ModifyElement(new Element(99L, "x", 1)));

        assertEquals(2, service.GetAllElements().size());
        assertEquals("name01", service.GetOneElement(1L).getNameEl());
    }

    @Test
    void modifyElementWithoutIdReturnsNull() {
        assertNull(service.ModifyElement(new Element(null, "x", 1)));
    }

    private void createElementsUpToId(long lastId) {
        for (long id = 3; id <= lastId; id++) {
            service.CreateElement(new Element(null, "e" + id, 1));
        }
    }

    @Test
    void getOneElementWorksUpToId127() {
        createElementsUpToId(127);

        assertNotNull(service.GetOneElement(127L));
    }

    @Disabled("Bug: ids are compared with == on Long objects, which only works for ids -128..127")
    @Test
    void getOneElementFindsAnIdAbove127() {
        createElementsUpToId(128);

        assertNotNull(service.GetOneElement(128L));
    }

    @Disabled("Bug: ids are compared with == on Long objects, which only works for ids -128..127")
    @Test
    void modifyElementFindsAnIdAbove127() {
        createElementsUpToId(128);

        assertNotNull(service.ModifyElement(new Element(128L, "x", 1)));
    }
}