package com.backend.wavelenght.storage;

import java.io.*;
import java.nio.file.*;
import java.util.Objects;
import java.util.stream.Stream;

public class PersistentStorageLocal implements IPersistentStorage {
    private final Path location;
    private static final ObjectInputFilter FILTER = ObjectInputFilter.Config.createFilter(
            "maxdepth=16;maxarray=10000000;maxrefs=30000000;maxbytes=536870912;"
            + "com.backend.wavelenght.models.Annotation;com.backend.wavelenght.models.View;"
            + "com.backend.wavelenght.models.Signals;com.backend.wavelenght.models.StorageItem;"
            + "com.backend.wavelenght.models.Point;com.backend.wavelenght.models.AxisRange;"
            + "com.backend.wavelenght.models.Unit;java.util.UUID;java.lang.Enum;java.lang.String;!*");

    public PersistentStorageLocal(String location) {
        this.location = Path.of(location).toAbsolutePath().normalize();
    }
    private Path folder(IStorageItem item) {
        return location.resolve(Objects.requireNonNull(item.getId()).toString());
    }
    private Path current(IStorageItem item) { return folder(item).resolve("current.bin"); }
    private Path deleted(IStorageItem item) { return folder(item).resolve("deleted.bin"); }
    private Path versions(IStorageItem item) { return folder(item).resolve("versions"); }
    private Path version(IStorageItem item, int id) {
        if (id < 1) throw new IllegalArgumentException("Invalid snapshot ID");
        return versions(item).resolve(id + ".bin");
    }
    private void replace(Path source, Path target) throws IOException {
        try {
            Files.move(source, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException e) {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }
    private void save(IStorageItem item, Path path) {
        try {
            Files.createDirectories(path.getParent());
            Path temporary = Files.createTempFile(path.getParent(), "item-", ".tmp");
            try {
                try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(temporary))) {
                    out.writeObject(item);
                }
                replace(temporary, path);
            } finally {
                Files.deleteIfExists(temporary);
            }
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
    private IStorageItem readSaved(IStorageItem item, Path path) {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(path))) {
            in.setObjectInputFilter(FILTER);
            if (!(in.readObject() instanceof IStorageItem saved)
                    || !item.getId().equals(saved.getId())
                    || item.getClass() != saved.getClass()) {
                throw new IllegalArgumentException("Item type or ID does not match");
            }
            return saved;
        } catch (IOException e) { throw new UncheckedIOException(e); }
        catch (ClassNotFoundException e) { throw new IllegalStateException(e); }
    }
    private void load(IStorageItem item, Path path) {
        item.restoreFrom(readSaved(item, path));
    }
    @Override public synchronized PersistentStorageLocal read(IStorageItem item) {
        load(item, current(item));
        return this;
    }
    @Override public synchronized PersistentStorageLocal write(IStorageItem item) {
        if (Files.exists(deleted(item))) throw new IllegalStateException("Item is deleted");
        if (Files.exists(current(item))) readSaved(item, current(item));
        item.update();
        // Save the version first: a failed version write must not overwrite current.bin.
        int id = saveNextSnapshot(item);
        try {
            save(item, current(item));
        } catch (RuntimeException e) {
            try { Files.deleteIfExists(version(item, id)); }
            catch (IOException cleanup) { e.addSuppressed(cleanup); }
            throw e;
        }
        return this;
    }
    @Override public synchronized PersistentStorageLocal update(IStorageItem item) {
        requireCurrent(item);
        return write(item);
    }
    @Override public synchronized PersistentStorageLocal delete(IStorageItem item) {
        readSaved(item, current(item));
        move(current(item), deleted(item));
        return this;
    }
    @Override public synchronized PersistentStorageLocal restore(IStorageItem item) {
        IStorageItem saved = readSaved(item, deleted(item));
        item.restoreFrom(saved);
        move(deleted(item), current(item));
        return this;
    }
    private void move(Path source, Path target) {
        try { Files.move(source, target); }
        catch (IOException e) { throw new UncheckedIOException(e); }
    }
    private void requireCurrent(IStorageItem item) {
        if (!Files.isRegularFile(current(item))) throw new IllegalStateException("Item is not saved");
    }
    private int saveNextSnapshot(IStorageItem item) {
        Path counter = folder(item).resolve("last-snapshot.txt");
        try {
            Files.createDirectories(counter.getParent());
            int last = Files.exists(counter) ? Integer.parseInt(Files.readString(counter).trim()) : 0;
            int[] existing = getSnapshotList(item);
            if (existing.length != 0) last = Math.max(last, existing[existing.length - 1]);
            int next = Math.addExact(last, 1);
            Path temp = Files.createTempFile(counter.getParent(), "counter-", ".tmp");
            try {
                Files.writeString(temp, Integer.toString(next));
                replace(temp, counter);
            } finally { Files.deleteIfExists(temp); }
            save(item, version(item, next));
            return next;
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
    @Override public synchronized PersistentStorageLocal snapshot(IStorageItem item) {
        requireCurrent(item);
        readSaved(item, current(item));
        saveNextSnapshot(item);
        return this;
    }
    @Override public synchronized PersistentStorageLocal getSnapshot(IStorageItem item, int id) {
        load(item, version(item, id));
        return this;
    }
    @Override public synchronized PersistentStorageLocal removeSnapshot(IStorageItem item, int id) {
        Path path = version(item, id);
        readSaved(item, path);
        try { Files.delete(path); }
        catch (IOException e) { throw new UncheckedIOException(e); }
        return this;
    }
    @Override public synchronized int[] getSnapshotList(IStorageItem item) {
        Path path = versions(item);
        if (!Files.exists(path)) return new int[0];
        try (Stream<Path> files = Files.list(path)) {
            return files.filter(Files::isRegularFile).map(p -> p.getFileName().toString())
                    .filter(name -> name.matches("[1-9][0-9]*\\.bin"))
                    .mapToInt(name -> Integer.parseInt(name.substring(0, name.length() - 4)))
                    .sorted().toArray();
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
}
