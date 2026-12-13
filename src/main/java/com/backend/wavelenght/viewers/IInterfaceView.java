package com.backend.wavelenght.viewers;

import java.util.List;

public interface IInterfaceView {
    IInterfaceView setSizeX(float x);
    IInterfaceView setSizeY(float y);
    float getSizeX();
    float getSizeY();
    IInterfaceView show();
    IInterfaceView hide();
    boolean isVisible();
    IInterfaceView addItem(IInterfaceItem item);
    IInterfaceView removeItem(IInterfaceItem item);
    List<IInterfaceItem> getItems();
}
