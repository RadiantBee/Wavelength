package com.backend.wavelength.models;

import com.backend.wavelength.storage.IPersistentStorage;
import com.backend.wavelength.storage.IStorageItem;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class AnnotationTest {

    private Annotation newAnnotation() {
        return new Annotation(UUID.randomUUID(), "text", "title");
    }

    @Test
    void constructorStoresOwnerContentAndTitle() {
        UUID owner = UUID.randomUUID();

        Annotation a = new Annotation(owner, "my text", "my title");

        assertNotNull(a.getId());
        assertEquals(owner, a.getOwner());
        assertEquals("my text", a.getContent());
        assertEquals("my title", a.getTitle());
        assertEquals("Annotation", a.getType());
    }

    @Test
    void eachAnnotationGetsItsOwnId() {
        UUID owner = UUID.randomUUID();

        assertNotEquals(new Annotation(owner, "a", "t").getId(),
                new Annotation(owner, "a", "t").getId());
    }

    @Test
    void modifiedAtIsSetWhenCreated() {
        long before = System.currentTimeMillis();

        Annotation a = newAnnotation();

        assertTrue(a.getModifiedAt() >= before);
        assertTrue(a.getModifiedAt() <= System.currentTimeMillis());
    }

    @Test
    void contentOfExactly1000CharactersIsAccepted() {
        Annotation a = newAnnotation();

        a.setContent("x".repeat(1000));

        assertEquals(1000, a.getContent().length());
    }

    @Test
    void contentOf1001CharactersIsRejected() {
        Annotation a = newAnnotation();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> a.setContent("x".repeat(1001)));

        assertEquals("Annotation exceeds 1000 characters", ex.getMessage());
        assertEquals("text", a.getContent());
    }

    @Test
    void nullContentIsRejected() {
        assertThrows(NullPointerException.class, () -> newAnnotation().setContent(null));
    }

    @Test
    void nullTitleIsRejected() {
        assertThrows(NullPointerException.class, () -> newAnnotation().setTitle(null));
    }

        @Test
    void copyConstructorCopiesValuesButIsIndependent() {
        Annotation original = newAnnotation();

        Annotation copy = new Annotation(original);

        assertNotSame(original, copy);
        assertEquals(original.getId(), copy.getId());
        assertEquals(original.getOwner(), copy.getOwner());
        assertEquals("text", copy.getContent());
        assertEquals(original.getModifiedAt(), copy.getModifiedAt());

        copy.setContent("changed");
        assertEquals("text", original.getContent());
    }

    @Test
    void updateReturnsSameAnnotationAndDoesNotMoveTimeBackwards() {
        Annotation a = newAnnotation();
        long before = a.getModifiedAt();

        assertSame(a, a.update());

        assertTrue(a.getModifiedAt() >= before);
    }

    @Test
    void setOwnerChangesOwnerAndRejectsNull() {
        Annotation a = newAnnotation();
        UUID newOwner = UUID.randomUUID();

        assertSame(a, a.setOwner(newOwner));

        assertEquals(newOwner, a.getOwner());
        assertThrows(NullPointerException.class, () -> a.setOwner(null));
    }

    @Test
    void restoreFromCopiesEverythingFromItemWithSameId() {
        UUID id = UUID.randomUUID();
        UUID otherOwner = UUID.randomUUID();
        Annotation target = new Annotation(id, UUID.randomUUID(), "old", "old title");
        Annotation source = new Annotation(id, otherOwner, "new", "new title");

        Annotation result = target.restoreFrom(source);

        assertSame(target, result);
        assertEquals("new", target.getContent());
        assertEquals("new title", target.getTitle());
        assertEquals(otherOwner, target.getOwner());
        assertEquals(source.getModifiedAt(), target.getModifiedAt());
    }

    @Test
    void restoreFromRejectsDifferentId() {
        Annotation a = newAnnotation();
        Annotation other = newAnnotation();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> a.restoreFrom(other));

        assertEquals("Item type or ID does not match", ex.getMessage());
    }

    @Test
    void restoreFromRejectsNullAndOtherTypes() {
        Annotation a = newAnnotation();
        IStorageItem otherType = mock(IStorageItem.class);

        assertThrows(IllegalArgumentException.class, () -> a.restoreFrom(null));
        assertThrows(IllegalArgumentException.class, () -> a.restoreFrom(otherType));
    }

    @Test
    void writeAndReadFailWithoutAssociatedStorage() {
        Annotation a = newAnnotation();

        IllegalStateException ex = assertThrows(IllegalStateException.class, a::write);

        assertEquals("No persistent storage associated", ex.getMessage());
        assertThrows(IllegalStateException.class, a::read);
    }

    @Test
    void associatedStorageIsUsedByWriteAndRead() {
        Annotation a = newAnnotation();
        IPersistentStorage storage = mock(IPersistentStorage.class);

        a.associateStorage(storage);
        a.write();
        a.read();

        verify(storage).write(a);
        verify(storage).read(a);
        assertThrows(NullPointerException.class, () -> a.associateStorage(null));
    }
}