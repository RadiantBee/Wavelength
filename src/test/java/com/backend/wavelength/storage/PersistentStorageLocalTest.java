package com.backend.wavelength.storage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.UUID;

import com.backend.wavelength.models.Annotation;
import com.backend.wavelength.models.AxisRange;
import com.backend.wavelength.models.Point;
import com.backend.wavelength.models.Signals;
import com.backend.wavelength.models.Unit;
import com.backend.wavelength.models.View;

import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.util.ArrayList;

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

        private Annotation newAnnotation(String content) {
        return new Annotation(UUID.randomUUID(), content, "title");
    }

    private Annotation sameItem(Annotation a) {
        return new Annotation(a.getId(), a.getOwner(), "placeholder", "placeholder");
    }

    @Test
    void writeThenReadRestoresSavedValues() {
        Annotation saved = newAnnotation("original");
        storage.write(saved);

        Annotation reopened = sameItem(saved);
        storage.read(reopened);

        assertEquals("original", reopened.getContent());
        assertEquals("title", reopened.getTitle());
        assertEquals(saved.getOwner(), reopened.getOwner());
        assertEquals(saved.getModifiedAt(), reopened.getModifiedAt());
    }

    @Test
    void readReturnsTheLatestSavedVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);
        a.setContent("v2");
        storage.write(a);

        Annotation reopened = sameItem(a);
        storage.read(reopened);

        assertEquals("v2", reopened.getContent());
    }

        @Test
    void everyWriteCreatesANewVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);
        a.setContent("v2");
        storage.write(a);

        assertArrayEquals(new int[]{1, 2}, storage.getSnapshotList(a));
    }

    @Test
    void getSnapshotRestoresAnEarlierVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);
        a.setContent("v2");
        storage.write(a);

        storage.getSnapshot(a, 1);
        assertEquals("v1", a.getContent());

        storage.getSnapshot(a, 2);
        assertEquals("v2", a.getContent());
    }

    @Test
    void updateSavesANewVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);
        a.setContent("v2");

        storage.update(a);

        assertArrayEquals(new int[]{1, 2}, storage.getSnapshotList(a));
    }

    @Test
    void snapshotAddsAVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);

        storage.snapshot(a);

        assertArrayEquals(new int[]{1, 2}, storage.getSnapshotList(a));
    }

    @Test
    void removeSnapshotRemovesOnlyThatVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);
        a.setContent("v2");
        storage.write(a);

        storage.removeSnapshot(a, 1);

        assertArrayEquals(new int[]{2}, storage.getSnapshotList(a));
    }

    @Test
    void snapshotIdsAreNotReusedAfterRemoval() {
        Annotation a = newAnnotation("v1");
        storage.write(a);
        storage.write(a);
        storage.removeSnapshot(a, 2);

        storage.write(a);

        assertArrayEquals(new int[]{1, 3}, storage.getSnapshotList(a));
    }

    @Test
    void removeSnapshotFailsForUnknownVersion() {
        Annotation a = newAnnotation("v1");
        storage.write(a);

        assertThrows(UncheckedIOException.class, () -> storage.removeSnapshot(a, 99));
    }

    @Test
    void deleteOnlyMarksTheItemAsDeleted() {
        Annotation a = newAnnotation("keep me");
        storage.write(a);

        storage.delete(a);

        Path folder = tempDir.resolve(a.getId().toString());
        assertFalse(Files.exists(folder.resolve("current.bin")));
        assertTrue(Files.exists(folder.resolve("deleted.bin")));
        assertThrows(UncheckedIOException.class, () -> storage.read(sameItem(a)));
    }

    @Test
    void deletedItemCannotBeWrittenAgain() {
        Annotation a = newAnnotation("gone");
        storage.write(a);
        storage.delete(a);

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> storage.write(a));

        assertEquals("Item is deleted", ex.getMessage());
    }

    @Test
    void restoreBringsADeletedItemBack() {
        Annotation a = newAnnotation("back again");
        storage.write(a);
        storage.delete(a);

        storage.restore(a);

        Annotation reopened = sameItem(a);
        storage.read(reopened);
        assertEquals("back again", reopened.getContent());
        Path folder = tempDir.resolve(a.getId().toString());
        assertTrue(Files.exists(folder.resolve("current.bin")));
        assertFalse(Files.exists(folder.resolve("deleted.bin")));
    }

    @Test
    void versionsSurviveDeleteAndRestore() {
        Annotation a = newAnnotation("v1");
        storage.write(a);

        storage.delete(a);
        storage.restore(a);

        assertArrayEquals(new int[]{1}, storage.getSnapshotList(a));
    }

    @Test
    void readRejectsFilesContainingNotAllowedClasses() throws Exception {
        Annotation a = newAnnotation("x");
        Path folder = tempDir.resolve(a.getId().toString());
        Files.createDirectories(folder);
        try (ObjectOutputStream out = new ObjectOutputStream(
                Files.newOutputStream(folder.resolve("current.bin")))) {
            out.writeObject(new ArrayList<String>());
        }

        assertThrows(UncheckedIOException.class, () -> storage.read(a));
    }

        @Test
    void signalsSurviveSaveAndReload() {
        UUID id = UUID.randomUUID();
        UUID owner = UUID.randomUUID();
        Signals saved = new Signals(id, owner, new Point[]{
                new Point(1.0, 2.0, Unit.SECOND),
                new Point(3.0, 4.0, Unit.MILLIVOLT)});
        storage.write(saved);

        Signals reopened = new Signals(id, owner, new Point[0]);
        storage.read(reopened);

        Point[] points = reopened.getPoints();
        assertEquals(2, points.length);
        assertEquals(3.0, points[1].getX());
        assertEquals(4.0, points[1].getY());
        assertSame(Unit.MILLIVOLT, points[1].getUnit());
    }

    @Test
    void viewSurvivesSaveAndReload() {
        UUID id = UUID.randomUUID();
        UUID owner = UUID.randomUUID();
        View saved = new View(id, owner, new AxisRange(0.0, 100.0, 1.5), new AxisRange(-5.0, 5.0, 2.0));
        storage.write(saved);

        View reopened = new View(id, owner, new AxisRange(0.0, 1.0, 1.0), new AxisRange(0.0, 1.0, 1.0));
        storage.read(reopened);

        assertEquals(100.0, reopened.getRangeX().getRangeEnd());
        assertEquals(1.5, reopened.getRangeX().getZoom());
        assertEquals(-5.0, reopened.getRangeY().getRangeStart());
    }
}