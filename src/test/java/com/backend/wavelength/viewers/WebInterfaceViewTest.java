package com.backend.wavelength.viewers;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WebInterfaceViewTest {

    private static class TestItem extends InterfaceItem {
    }

    @Test
    void pathIsEmptyByDefault() {
        assertEquals("", new WebInterfaceView().getPath());
    }

    @Test
    void setPathStoresPathAndReturnsSameView() {
        WebInterfaceView view = new WebInterfaceView();

        assertSame(view, view.setPath("/signals/view"));

        assertEquals("/signals/view", view.getPath());
    }

    @Test
    void nullPathIsRejectedAndKeepsOldPath() {
        WebInterfaceView view = new WebInterfaceView().setPath("/old");

        assertThrows(NullPointerException.class, () -> view.setPath(null));

        assertEquals("/old", view.getPath());
    }

    @Test
    void behavesLikeAnInterfaceViewForItems() {
        WebInterfaceView view = new WebInterfaceView();
        TestItem item = new TestItem();

        view.addItem(item);

        assertSame(view, item.getInterfaceView());
        assertEquals(1, view.getItems().size());
    }
}