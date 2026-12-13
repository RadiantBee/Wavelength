package com.backend.wavelength.repositories.intarface;

public interface IDatabaseConnection {
    public void connect();
    public void disconnect();
    public void write(IDatabaseItem item);
    public void read(IDatabaseItem item);
    public void delete(IDatabaseItem item);
}
