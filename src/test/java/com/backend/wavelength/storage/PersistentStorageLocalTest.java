package com.backend.wavelength.storage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PersistentStorageLocalTest {

    @TempDir
    Path tempDir;

    private PersistentStorageLocal storage;
    private IStorageItem item;

    @BeforeEach
    void setUp() {
        storage = new PersistentStorageLocal(tempDir.toString());
        item = mock(IStorageItem.class);
        when(item.getId()).thenReturn(UUID.randomUUID());
    }

    @Test
    void snapshotListIsEmptyForItemThatWasNeverSaved() {
        assertEquals(0, storage.getSnapshotList(item).length);
    }

    @Test
    void getSnapshotRejectsIdBelowOne() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> storage.getSnapshot(item, 0));

        assertEquals("Invalid snapshot ID", ex.getMessage());
    }

    @Test
    void removeSnapshotRejectsIdBelowOne() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> storage.removeSnapshot(item, -1));

        assertEquals("Invalid snapshot ID", ex.getMessage());
    }

        @Test
    void snapshotFailsWhenItemWasNeverSaved() {
        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> storage.snapshot(item));

        assertEquals("Item is not saved", ex.getMessage());
    }

    @Test
    void updateFailsWhenItemWasNeverSaved() {
        IllegalStateException ex = assertThrows(IllegalStateException.class,
                () -> storage.update(item));

        assertEquals("Item is not saved", ex.getMessage());
    }

    @Test
    void readFailsWhenNothingWasSaved() {
        assertThrows(UncheckedIOException.class, () -> storage.read(item));
    }

    @Test
    void deleteFailsWhenNothingWasSaved() {
        assertThrows(UncheckedIOException.class, () -> storage.delete(item));
    }

    @Test
    void restoreFailsWhenItemWasNotDeleted() {
        assertThrows(UncheckedIOException.class, () -> storage.restore(item));
    }

    @Test
    void itemWithoutIdIsRejected() {
        IStorageItem noId = mock(IStorageItem.class);   // getId() returns null

        assertThrows(NullPointerException.class, () -> storage.getSnapshotList(noId));
    }
}