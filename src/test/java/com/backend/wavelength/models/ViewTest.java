package com.backend.wavelength.models;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ViewTest {

    private AxisRange x = new AxisRange(0.0, 100.0, 1.0);
    private AxisRange y = new AxisRange(-5.0, 5.0, 2.0);

    @Test
    void constructorStoresOwnerAndRanges() {
        UUID owner = UUID.randomUUID();

        View v = new View(owner, x, y);

        assertNotNull(v.getId());
        assertEquals(owner, v.getOwner());
        assertSame(x, v.getRangeX());
        assertSame(y, v.getRangeY());
        assertEquals("View", v.getType());
    }

    @Test
    void nullRangesAreRejected() {
        UUID owner = UUID.randomUUID();

        assertThrows(NullPointerException.class, () -> new View(owner, null, y));
        assertThrows(NullPointerException.class, () -> new View(owner, x, null));
    }

    @Test
    void settersChangeRangesAndRejectNull() {
        View v = new View(UUID.randomUUID(), x, y);
        AxisRange other = new AxisRange(1.0, 2.0, 3.0);

        assertSame(v, v.setRangeX(other));
        assertSame(v, v.setRangeY(other));

        assertSame(other, v.getRangeX());
        assertSame(other, v.getRangeY());
        assertThrows(NullPointerException.class, () -> v.setRangeX(null));
        assertThrows(NullPointerException.class, () -> v.setRangeY(null));
    }

    @Test
    void copyConstructorCopiesValuesButIsIndependent() {
        View original = new View(UUID.randomUUID(), x, y);

        View copy = new View(original);
        copy.setRangeX(new AxisRange(1.0, 2.0, 1.0));

        assertEquals(original.getId(), copy.getId());
        assertSame(x, original.getRangeX());
    }

    @Test
    void restoreFromCopiesRangesOwnerAndTimeFromItemWithSameId() {
        UUID id = UUID.randomUUID();
        UUID newOwner = UUID.randomUUID();
        View target = new View(id, UUID.randomUUID(), x, y);
        AxisRange newX = new AxisRange(10.0, 20.0, 4.0);
        View source = new View(id, newOwner, newX, y);

        View result = target.restoreFrom(source);

        assertSame(target, result);
        assertEquals(10.0, target.getRangeX().getRangeStart());
        assertEquals(newOwner, target.getOwner());
        assertEquals(source.getModifiedAt(), target.getModifiedAt());
    }

    @Test
    void restoreFromRejectsDifferentIdAndOtherTypes() {
        UUID id = UUID.randomUUID();
        View target = new View(id, UUID.randomUUID(), x, y);
        View otherId = new View(UUID.randomUUID(), x, y);
        Annotation otherType = new Annotation(id, UUID.randomUUID(), "a", "t");

        assertThrows(IllegalArgumentException.class, () -> target.restoreFrom(otherId));
        assertThrows(IllegalArgumentException.class, () -> target.restoreFrom(otherType));
        assertThrows(IllegalArgumentException.class, () -> target.restoreFrom(null));
    }

    @Test
    void setOwnerChangesOwnerAndRejectsNull() {
        View v = new View(UUID.randomUUID(), x, y);
        UUID newOwner = UUID.randomUUID();

        assertSame(v, v.setOwner(newOwner));

        assertEquals(newOwner, v.getOwner());
        assertThrows(NullPointerException.class, () -> v.setOwner(null));
    }
}