package com.backend.wavelenght.viewers;

import java.util.Objects;

public abstract class InterfaceItem implements IInterfaceItem {
    private float sizeX, sizeY, positionX, positionY;
    private IInterfaceItem anchor;
    private int zIndex;
    private boolean visible = true;

    public InterfaceItem setSizeX(float x) { sizeX = x; return this; }
    public InterfaceItem setSizeY(float y) { sizeY = y; return this; }
    public float getSizeX() { return sizeX; }
    public float getSizeY() { return sizeY; }
    public InterfaceItem setPositionX(float x) { positionX = x; return this; }
    public InterfaceItem setPositionY(float y) { positionY = y; return this; }
    public float getPositionX() { return positionX; }
    public float getPositionY() { return positionY; }
    public InterfaceItem setAnchor(IInterfaceItem item) { anchor = item; return this; }
    public IInterfaceItem getAnchor() { return anchor; }
    public InterfaceItem associateInterfaceView(IInterfaceView view) {
        Objects.requireNonNull(view).addItem(this);
        return this;
    }
    public InterfaceItem setZIndex(int z) { zIndex = z; return this; }
    public int getZIndex() { return zIndex; }
    public InterfaceItem show() { visible = true; return this; }
    public InterfaceItem hide() { visible = false; return this; }
    public boolean isVisible() { return visible; }
}
