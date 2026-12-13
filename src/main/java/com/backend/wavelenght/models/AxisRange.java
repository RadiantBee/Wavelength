package com.backend.wavelenght.models;

import java.io.Serializable;

public class AxisRange implements Serializable {
    private static final long serialVersionUID = 1L;
    private final double rangeStart;
    private final double rangeEnd;
    private final double zoom;

    public AxisRange(double rangeStart, double rangeEnd, double zoom) {
        if (!Double.isFinite(rangeStart) || !Double.isFinite(rangeEnd)
                || rangeStart > rangeEnd || !Double.isFinite(zoom) || zoom <= 0) {
            throw new IllegalArgumentException("Invalid axis range or zoom");
        }
        this.rangeStart = rangeStart;
        this.rangeEnd = rangeEnd;
        this.zoom = zoom;
    }

    public double getRangeStart() { return rangeStart; }
    public double getRangeEnd() { return rangeEnd; }
    public double getZoom() { return zoom; }
    public boolean contains(double x) { return x >= rangeStart && x <= rangeEnd; }
}
