package com.backend.wavelenght.models;

import com.backend.wavelenght.storage.IStorageItem;
import java.util.Objects;
import java.util.UUID;

import java.util.Arrays;

public class Signals extends StorageItem {
    private static final long serialVersionUID = 1L;
    private Point[] points;

    public Signals(UUID owner, Point[] points) {
        this(UUID.randomUUID(), owner, points);
    }
    public Signals(UUID id, UUID owner, Point[] points) {
        super(id, owner);
        setPoints(points);
    }
    public Signals(Signals source) {
        super(source);
        setPoints(source.points);
    }
    public Point[] getPoints() { return points.clone(); }
    public Signals setPoints(Point[] points) {
        Point[] copy = Objects.requireNonNull(points).clone();
        for (Point point : copy) Objects.requireNonNull(point);
        this.points = copy;
        return this;
    }
    public Point[] getPoints(AxisRange range) {
        Objects.requireNonNull(range);
        return Arrays.stream(points).filter(p -> range.contains(p.getX())).toArray(Point[]::new);
    }

    @Override public String getType() { return "Signals"; }
    @Override public Signals update() { super.update(); return this; }
    @Override public Signals setOwner(UUID owner) { super.setOwner(owner); return this; }

    @Override
    public Signals restoreFrom(IStorageItem source) {
        validateRestore(source);
        if (!(source instanceof Signals typed)) {
            throw new IllegalArgumentException("Expected Signals");
        }
        Signals copy = new Signals(typed);
        points = copy.points;
        restoreMetadata(copy);
        return this;
    }
}
