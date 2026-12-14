package com.backend.wavelenght.repositories.intarface;

public interface IDatabaseConnection {
    public IDatabaseConnection connect();
    public IDatabaseConnection disconnect();
    public IDatabaseConnection write(IDatabaseItem item);
    public IDatabaseConnection read(IDatabaseItem item);
    public IDatabaseConnection delete(IDatabaseItem item);
}
