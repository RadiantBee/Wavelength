package com.backend.wavelength.viewers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class InterfaceItemTest {

    private static class TestItem extends InterfaceItem {
    }

    private TestItem item;

    @BeforeEach
    void setUp() {
        item = new TestItem();
    }

    @Test
    void newItemHasDefaultValues() {
        assertEquals(0f, item.getSizeX());
        assertEquals(0f, item.getSizeY());
        assertEquals(0f, item.getPositionX());
        assertEquals(0f, item.getPositionY());
        assertEquals(0, item.getZIndex());
        assertTrue(item.isVisible());
        assertNull(item.getAnchor());
        assertNull(item.getInterfaceView());
    }

    @Test
    void sizeSettersStoreValuesAndReturnSameItem() {
        assertSame(item, item.setSizeX(120.5f));
        assertSame(item, item.setSizeY(80f));

        assertEquals(120.5f, item.getSizeX());
        assertEquals(80f, item.getSizeY());
    }

    @Test
    void positionSettersStoreValuesAndReturnTheNewValue() {
        assertEquals(10f, item.setPositionX(10f));
        assertEquals(-4f, item.setPositionY(-4f));

        assertEquals(10f, item.getPositionX());
        assertEquals(-4f, item.getPositionY());
    }

    @Test
    void anchorCanBeSetAndCleared() {
        TestItem other = new TestItem();

        assertSame(item, item.setAnchor(other));
        assertSame(other, item.getAnchor());

        item.setAnchor(null);
        assertNull(item.getAnchor());
    }

    @Test
    void zIndexCanBeChanged() {
        assertSame(item, item.setZIndex(5));
        assertEquals(5, item.getZIndex());

        item.setZIndex(-2);
        assertEquals(-2, item.getZIndex());
    }

    @Test
    void hideAndShowChangeVisibility() {
        assertSame(item, item.hide());
        assertFalse(item.isVisible());

        assertSame(item, item.show());
        assertTrue(item.isVisible());
    }

    @Test
    void associateStoresTheViewAndNotifiesIt() {
        IInterfaceView view = mock(IInterfaceView.class);

        assertSame(item, item.associateInterfaceView(view));

        assertSame(view, item.getInterfaceView());
        verify(view).associateInterfaceItem(item);
    }

    @Test
    void associateRejectsNullView() {
        assertThrows(NullPointerException.class, () -> item.associateInterfaceView(null));
    }

    @Test
    void associatingTheSameViewTwiceNotifiesItOnlyOnce() {
        IInterfaceView view = mock(IInterfaceView.class);

        item.associateInterfaceView(view);
        item.associateInterfaceView(view);

        verify(view, times(1)).associateInterfaceItem(item);
        verify(view, never()).disassociateInterfaceItem(item);
    }

    @Test
    void associatingAnotherViewLeavesThePreviousOne() {
        IInterfaceView first = mock(IInterfaceView.class);
        IInterfaceView second = mock(IInterfaceView.class);
        item.associateInterfaceView(first);

        item.associateInterfaceView(second);

        verify(first).disassociateInterfaceItem(item);
        verify(second).associateInterfaceItem(item);
        assertSame(second, item.getInterfaceView());
    }

    @Test
    void disassociateClearsTheViewAndNotifiesIt() {
        IInterfaceView view = mock(IInterfaceView.class);
        item.associateInterfaceView(view);

        assertSame(item, item.disassociateInterfaceView());

        assertNull(item.getInterfaceView());
        verify(view).disassociateInterfaceItem(item);
    }

    @Test
    void disassociateWithoutAViewDoesNothing() {
        assertDoesNotThrow(() -> item.disassociateInterfaceView());

        assertNull(item.getInterfaceView());
    }
}