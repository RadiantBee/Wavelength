package com.backend.wavelenght.repositories.intarface;

public interface IDatabaseItem {
    public IDatabaseItem write();
    public IDatabaseItem read();
    public IDatabaseItem delete();
}
