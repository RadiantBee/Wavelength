package com.backend.wavelenght.models;

import com.backend.wavelenght.storage.IStorageItem;
import java.util.Objects;
import java.util.UUID;

public class View extends StorageItem {
    private static final long serialVersionUID = 1L;
    private AxisRange rangeX;
    private AxisRange rangeY;

    public View(UUID owner, AxisRange rangeX, AxisRange rangeY) {
        this(UUID.randomUUID(), owner, rangeX, rangeY);
    }
    public View(UUID id, UUID owner, AxisRange rangeX, AxisRange rangeY) {
        super(id, owner);
        setRangeX(rangeX);
        setRangeY(rangeY);
    }
    public View(View source) {
        super(source);
        setRangeX(source.getRangeX());
        setRangeY(source.getRangeY());
    }
    public AxisRange getRangeX() { return rangeX; }
    public View setRangeX(AxisRange rangeX) {
        this.rangeX = Objects.requireNonNull(rangeX);
        return this;
    }
    public AxisRange getRangeY() { return rangeY; }
    public View setRangeY(AxisRange rangeY) {
        this.rangeY = Objects.requireNonNull(rangeY);
        return this;
    }

    @Override public String getType() { return "View"; }
    @Override public View update() { super.update(); return this; }
    @Override public View setOwner(UUID owner) { super.setOwner(owner); return this; }

    @Override
    public View restoreFrom(IStorageItem source) {
        validateRestore(source);
        if (!(source instanceof View typed)) {
            throw new IllegalArgumentException("Expected View");
        }
        View copy = new View(typed);
        rangeX = copy.rangeX;
        rangeY = copy.rangeY;
        restoreMetadata(copy);
        return this;
    }
}
