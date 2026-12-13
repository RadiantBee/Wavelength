package com.backend.wavelenght.models;

import java.io.Serializable;
import java.util.Objects;

public class Point implements Serializable {
    private static final long serialVersionUID = 1L;
    private final double x;
    private final double y;
    private final Unit unit;

    public Point(double x, double y, Unit unit) {
        this.x = x;
        this.y = y;
        this.unit = Objects.requireNonNull(unit);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public Unit getUnit() { return unit; }
}
