package com.backend.wavelenght.storage;

import java.io.Serializable;
import java.util.UUID;

public interface IStorageItem extends Serializable {
    UUID getId();
    UUID getOwner();
    long getModifiedAt();
    String getType();
    IStorageItem update();
    IStorageItem restoreFrom(IStorageItem item);
}
