package com.backend.wavelength.models;

import com.backend.wavelength.storage.IStorageItem;
import com.backend.wavelength.storage.IPersistentStorage;
import java.util.Objects;
import java.util.UUID;

public abstract class StorageItem implements IStorageItem {
    private static final long serialVersionUID = 1L;
    private final UUID id;
    private UUID owner;
    private long modifiedAt;
    private transient IPersistentStorage storage;

    protected StorageItem(UUID id, UUID owner) {
        this.id = Objects.requireNonNull(id);
        this.owner = Objects.requireNonNull(owner);
        this.modifiedAt = System.currentTimeMillis();
    }

    protected StorageItem(StorageItem source) {
        this(source.getId(), source.getOwner());
        this.modifiedAt = source.getModifiedAt();
        this.storage = source.storage;
    }

    public UUID getId() { return id; }
    public UUID getOwner() { return owner; }
    public StorageItem setOwner(UUID owner) {
        this.owner = Objects.requireNonNull(owner);
        return this;
    }
    public long getModifiedAt() { return modifiedAt; }
    public StorageItem update() {
        modifiedAt = System.currentTimeMillis();
        return this;
    }

    @Override
    public StorageItem associateStorage(IPersistentStorage storage) {
        this.storage = Objects.requireNonNull(storage);
        return this;
    }

    private IPersistentStorage requireStorage() {
        if (storage == null) throw new IllegalStateException("No persistent storage associated");
        return storage;
    }

    @Override
    public StorageItem read() {
        requireStorage().read(this);
        return this;
    }

    @Override
    public StorageItem write() {
        requireStorage().write(this);
        return this;
    }

    protected final void validateRestore(IStorageItem source) {
        if (source == null || source.getClass() != getClass()
                || !id.equals(source.getId())) {
            throw new IllegalArgumentException("Item type or ID does not match");
        }
    }

    protected final void restoreMetadata(IStorageItem source) {
        validateRestore(source);
        owner = Objects.requireNonNull(source.getOwner());
        modifiedAt = source.getModifiedAt();
    }

    public abstract StorageItem restoreFrom(IStorageItem source);
}
