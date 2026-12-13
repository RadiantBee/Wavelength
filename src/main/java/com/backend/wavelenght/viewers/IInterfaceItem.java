package com.backend.wavelenght.viewers;

public interface IInterfaceItem {
    IInterfaceItem setSizeX(float x);
    IInterfaceItem setSizeY(float y);
    float getSizeX();
    float getSizeY();
    IInterfaceItem setPositionX(float x);
    IInterfaceItem setPositionY(float y);
    float getPositionX();
    float getPositionY();
    IInterfaceItem setAnchor(IInterfaceItem item);
    IInterfaceItem getAnchor();
    IInterfaceItem associateInterfaceView(IInterfaceView view);
    IInterfaceItem setZIndex(int z);
    int getZIndex();
    IInterfaceItem show();
    IInterfaceItem hide();
    boolean isVisible();
}
