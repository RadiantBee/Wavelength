package com.backend.wavelength.repositories.intarface;

public interface IDatabaseItem {
    public IDatabaseItem write();
    public IDatabaseItem read();
    public IDatabaseItem delete();
}
