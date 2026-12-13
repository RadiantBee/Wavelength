package com.backend.wavelenght.models;

import com.backend.wavelenght.storage.IStorageItem;
import java.util.Objects;
import java.util.UUID;

public abstract class StorageItem implements IStorageItem {
    private static final long serialVersionUID = 1L;
    private final UUID id;
    private UUID owner;
    private long modifiedAt;

    protected StorageItem(UUID id, UUID owner) {
        this.id = Objects.requireNonNull(id);
        this.owner = Objects.requireNonNull(owner);
        this.modifiedAt = System.currentTimeMillis();
    }

    protected StorageItem(StorageItem source) {
        this(source.getId(), source.getOwner());
        this.modifiedAt = source.getModifiedAt();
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
