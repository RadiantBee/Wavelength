package com.backend.wavelength.storage;

import java.io.Serializable;
import java.util.UUID;

public interface IStorageItem extends Serializable {
    UUID getId();
    UUID getOwner();
    long getModifiedAt();
    String getType();
    IStorageItem update();
    IStorageItem read();
    IStorageItem write();
    IStorageItem associateStorage(IPersistentStorage storage);
    IStorageItem restoreFrom(IStorageItem item);
}
