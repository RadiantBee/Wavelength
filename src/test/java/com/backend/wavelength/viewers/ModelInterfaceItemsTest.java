package com.backend.wavelength.viewers;

import com.backend.wavelength.models.Annotation;
import com.backend.wavelength.models.AxisRange;
import com.backend.wavelength.models.Point;
import com.backend.wavelength.models.Signals;
import com.backend.wavelength.models.View;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ModelInterfaceItemsTest {

    private Annotation annotation() {
        return new Annotation(UUID.randomUUID(), "text", "title");
    }

    private Signals signals() {
        return new Signals(UUID.randomUUID(), new Point[0]);
    }

    private View view() {
        return new View(UUID.randomUUID(), new AxisRange(0, 1, 1), new AxisRange(0, 1, 1));
    }

    @Test
    void annotationItemHoldsItsAnnotation() {
        Annotation a = annotation();

        AnnotationInterfaceItem item = new AnnotationInterfaceItem(a);

        assertSame(a, item.getAnnotation());
        assertTrue(item.isVisible());
    }

    @Test
    void annotationItemCanReplaceItsAnnotation() {
        AnnotationInterfaceItem item = new AnnotationInterfaceItem(annotation());
        Annotation other = annotation();

        assertSame(item, item.setAnnotation(other));

        assertSame(other, item.getAnnotation());
    }

    @Test
    void annotationItemRejectsNull() {
        assertThrows(NullPointerException.class, () -> new AnnotationInterfaceItem(null));
        AnnotationInterfaceItem item = new AnnotationInterfaceItem(annotation());
        assertThrows(NullPointerException.class, () -> item.setAnnotation(null));
    }

    @Test
    void signalsItemHoldsReplacesAndRejectsNull() {
        Signals s = signals();
        SignalsInterfaceItem item = new SignalsInterfaceItem(s);
        Signals other = signals();

        assertSame(s, item.getSignals());
        assertSame(item, item.setSignals(other));
        assertSame(other, item.getSignals());
        assertThrows(NullPointerException.class, () -> new SignalsInterfaceItem(null));
        assertThrows(NullPointerException.class, () -> item.setSignals(null));
    }

    @Test
    void viewItemHoldsReplacesAndRejectsNull() {
        View v = view();
        ViewInterfaceItem item = new ViewInterfaceItem(v);
        View other = view();

        assertSame(v, item.getView());
        assertSame(item, item.setView(other));
        assertSame(other, item.getView());
        assertThrows(NullPointerException.class, () -> new ViewInterfaceItem(null));
        assertThrows(NullPointerException.class, () -> item.setView(null));
    }

    @Test
    void modelItemsInheritLayoutBehaviour() {
        AnnotationInterfaceItem item = new AnnotationInterfaceItem(annotation());

        item.setSizeX(50f).setSizeY(20f).setZIndex(3).hide();

        assertEquals(50f, item.getSizeX());
        assertEquals(20f, item.getSizeY());
        assertEquals(3, item.getZIndex());
        assertFalse(item.isVisible());
    }
}