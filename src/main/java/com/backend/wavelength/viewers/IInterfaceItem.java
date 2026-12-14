package com.backend.wavelength.viewers;

public interface IInterfaceItem {
    IInterfaceItem setSizeX(float x);
    IInterfaceItem setSizeY(float y);
    float getSizeX();
    float getSizeY();
    float setPositionX(float x);
    float setPositionY(float y);
    float getPositionX();
    float getPositionY();
    IInterfaceItem setAnchor(IInterfaceItem item);
    IInterfaceItem getAnchor();
    IInterfaceView getInterfaceView();
    IInterfaceItem associateInterfaceView(IInterfaceView view);
    IInterfaceItem disassociateInterfaceView();
    IInterfaceItem setZIndex(int z);
    int getZIndex();
    IInterfaceItem show();
    IInterfaceItem hide();
    boolean isVisible();
}
