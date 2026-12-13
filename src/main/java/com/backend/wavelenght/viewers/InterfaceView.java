package com.backend.wavelenght.viewers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InterfaceView implements IInterfaceView {
    private float sizeX, sizeY;
    private boolean visible = true;
    private final List<IInterfaceItem> items = new ArrayList<>();

    public InterfaceView setSizeX(float x) { sizeX = x; return this; }
    public InterfaceView setSizeY(float y) { sizeY = y; return this; }
    public float getSizeX() { return sizeX; }
    public float getSizeY() { return sizeY; }
    public InterfaceView show() { visible = true; return this; }
    public InterfaceView hide() { visible = false; return this; }
    public boolean isVisible() { return visible; }
    public InterfaceView addItem(IInterfaceItem item) {
        Objects.requireNonNull(item);
        if (!items.contains(item)) items.add(item);
        return this;
    }
    public InterfaceView removeItem(IInterfaceItem item) {
        items.remove(item);
        return this;
    }
    public List<IInterfaceItem> getItems() { return List.copyOf(items); }
}
