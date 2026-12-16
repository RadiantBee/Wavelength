package com.backend.wavelength.models;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SignalsTest {

    private Point p(double x, double y) {
        return new Point(x, y, Unit.VOLT);
    }

    private Point[] threePoints() {
        return new Point[]{p(1, 10), p(2, 20), p(3, 30)};
    }

    @Test
    void constructorStoresOwnerAndPoints() {
        UUID owner = UUID.randomUUID();

        Signals s = new Signals(owner, threePoints());

        assertNotNull(s.getId());
        assertEquals(owner, s.getOwner());
        assertEquals(3, s.getPoints().length);
        assertEquals("Signals", s.getType());
    }

    @Test
    void getPointsReturnsACopy() {
        Signals s = new Signals(UUID.randomUUID(), threePoints());

        Point[] returned = s.getPoints();
        returned[0] = null;

        assertNotNull(s.getPoints()[0]);
    }

    @Test
    void setPointsCopiesTheInputArray() {
        Point[] input = threePoints();
        Signals s = new Signals(UUID.randomUUID(), input);

        input[0] = null;

        assertNotNull(s.getPoints()[0]);
    }

    @Test
    void nullPointsArrayIsRejected() {
        assertThrows(NullPointerException.class, () -> new Signals(UUID.randomUUID(), null));
    }

    @Test
    void arrayWithNullElementIsRejected() {
        Point[] withNull = new Point[]{p(1, 1), null};

        assertThrows(NullPointerException.class, () -> new Signals(UUID.randomUUID(), withNull));
    }

    @Test
    void emptyArrayIsAllowed() {
        Signals s = new Signals(UUID.randomUUID(), new Point[0]);

        assertEquals(0, s.getPoints().length);
    }

    @Test
    void getPointsInRangeKeepsOnlyPointsInsideIncludingBoundaries() {
        Signals s = new Signals(UUID.randomUUID(), threePoints());

        Point[] result = s.getPoints(new AxisRange(2.0, 3.0, 1.0));

        assertEquals(2, result.length);
        assertEquals(2.0, result[0].getX());
        assertEquals(3.0, result[1].getX());
    }

    @Test
    void getPointsInRangeReturnsEmptyWhenNothingMatches() {
        Signals s = new Signals(UUID.randomUUID(), threePoints());

        assertEquals(0, s.getPoints(new AxisRange(10.0, 20.0, 1.0)).length);
    }

    @Test
    void getPointsInRangeRejectsNullRange() {
        Signals s = new Signals(UUID.randomUUID(), threePoints());

        assertThrows(NullPointerException.class, () -> s.getPoints((AxisRange) null));
    }

    @Test
    void copyConstructorCopiesValuesButIsIndependent() {
        Signals original = new Signals(UUID.randomUUID(), threePoints());

        Signals copy = new Signals(original);
        copy.setPoints(new Point[]{p(9, 9)});

        assertEquals(original.getId(), copy.getId());
        assertEquals(3, original.getPoints().length);
        assertEquals(1, copy.getPoints().length);
    }

    @Test
    void restoreFromCopiesPointsOwnerAndTimeFromItemWithSameId() {
        UUID id = UUID.randomUUID();
        UUID newOwner = UUID.randomUUID();
        Signals target = new Signals(id, UUID.randomUUID(), new Point[]{p(1, 1)});
        Signals source = new Signals(id, newOwner, threePoints());

        Signals result = target.restoreFrom(source);

        assertSame(target, result);
        assertEquals(3, target.getPoints().length);
        assertEquals(newOwner, target.getOwner());
        assertEquals(source.getModifiedAt(), target.getModifiedAt());
    }

    @Test
    void restoreFromRejectsDifferentIdAndOtherTypes() {
        UUID id = UUID.randomUUID();
        Signals target = new Signals(id, UUID.randomUUID(), threePoints());
        Signals otherId = new Signals(UUID.randomUUID(), threePoints());
        Annotation otherType = new Annotation(id, UUID.randomUUID(), "a", "t");

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> target.restoreFrom(otherId));

        assertEquals("Item type or ID does not match", ex.getMessage());
        assertThrows(IllegalArgumentException.class, () -> target.restoreFrom(otherType));
        assertThrows(IllegalArgumentException.class, () -> target.restoreFrom(null));
    }

    @Test
    void setOwnerChangesOwnerAndRejectsNull() {
        Signals s = new Signals(UUID.randomUUID(), threePoints());
        UUID newOwner = UUID.randomUUID();

        assertSame(s, s.setOwner(newOwner));

        assertEquals(newOwner, s.getOwner());
        assertThrows(NullPointerException.class, () -> s.setOwner(null));
    }
}