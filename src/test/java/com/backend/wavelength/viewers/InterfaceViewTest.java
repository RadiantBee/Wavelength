package com.backend.wavelength.viewers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InterfaceViewTest {

    private static class TestItem extends InterfaceItem {
    }

    private InterfaceView view;

    @BeforeEach
    void setUp() {
        view = new InterfaceView();
    }

    @Test
    void newViewHasDefaultValues() {
        assertEquals(0f, view.getSizeX());
        assertEquals(0f, view.getSizeY());
        assertTrue(view.isVisible());
        assertEquals(0, view.getInterfaceItems().length);
        assertTrue(view.getItems().isEmpty());
    }

    @Test
    void sizeSettersStoreValuesAndReturnSameView() {
        assertSame(view, view.setSizeX(800f));
        assertSame(view, view.setSizeY(600f));

        assertEquals(800f, view.getSizeX());
        assertEquals(600f, view.getSizeY());
    }

    @Test
    void hideAndShowChangeVisibility() {
        assertSame(view, view.hide());
        assertFalse(view.isVisible());

        assertSame(view, view.show());
        assertTrue(view.isVisible());
    }

    @Test
    void addItemMakesTheViewAndTheItemKnowEachOther() {
        TestItem item = new TestItem();

        assertSame(view, view.addItem(item));

        assertSame(view, item.getInterfaceView());
        assertEquals(1, view.getItems().size());
        assertSame(item, view.getItems().get(0));
    }

    @Test
    void associatingFromTheItemSideAlsoRegistersItInTheView() {
        TestItem item = new TestItem();

        item.associateInterfaceView(view);

        assertSame(view, item.getInterfaceView());
        assertEquals(1, view.getInterfaceItems().length);
    }

    @Test
    void addingTheSameItemTwiceKeepsOneCopy() {
        TestItem item = new TestItem();

        view.addItem(item);
        view.addItem(item);

        assertEquals(1, view.getItems().size());
    }

    @Test
    void itemsKeepTheOrderTheyWereAdded() {
        TestItem a = new TestItem();
        TestItem b = new TestItem();
        TestItem c = new TestItem();

        view.addItem(a).addItem(b).addItem(c);

        assertArrayEquals(new IInterfaceItem[]{a, b, c}, view.getInterfaceItems());
    }

    @Test
    void removeItemBreaksTheLinkOnBothSides() {
        TestItem item = new TestItem();
        view.addItem(item);

        assertSame(view, view.removeItem(item));

        assertNull(item.getInterfaceView());
        assertTrue(view.getItems().isEmpty());
    }

    @Test
    void disassociatingFromTheItemSideAlsoRemovesItFromTheView() {
        TestItem item = new TestItem();
        view.addItem(item);

        item.disassociateInterfaceView();

        assertNull(item.getInterfaceView());
        assertTrue(view.getItems().isEmpty());
    }

    @Test
    void movingAnItemToAnotherViewRemovesItFromTheFirstOne() {
        InterfaceView second = new InterfaceView();
        TestItem item = new TestItem();
        view.addItem(item);

        second.addItem(item);

        assertTrue(view.getItems().isEmpty());
        assertEquals(1, second.getItems().size());
        assertSame(second, item.getInterfaceView());
    }

    @Test
    void removingAnItemThatBelongsToAnotherViewChangesNothing() {
        InterfaceView second = new InterfaceView();
        TestItem item = new TestItem();
        second.addItem(item);

        view.removeItem(item);

        assertSame(second, item.getInterfaceView());
        assertEquals(1, second.getItems().size());
    }

    @Test
    void nullItemsAreRejected() {
        assertThrows(NullPointerException.class, () -> view.addItem(null));
        assertThrows(NullPointerException.class, () -> view.removeItem(null));
        assertThrows(NullPointerException.class, () -> view.associateInterfaceItem(null));
        assertThrows(NullPointerException.class, () -> view.disassociateInterfaceItem(null));
    }

    @Test
    void returnedCollectionsAreCopies() {
        TestItem item = new TestItem();
        view.addItem(item);

        IInterfaceItem[] array = view.getInterfaceItems();
        array[0] = null;

        assertNotNull(view.getInterfaceItems()[0]);
        assertThrows(UnsupportedOperationException.class, () -> view.getItems().clear());
    }
}