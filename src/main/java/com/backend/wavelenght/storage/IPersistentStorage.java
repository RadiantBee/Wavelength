package com.backend.wavelenght.storage;

public interface IPersistentStorage {
    IPersistentStorage read(IStorageItem item);
    IPersistentStorage write(IStorageItem item);
    IPersistentStorage delete(IStorageItem item);
    IPersistentStorage restore(IStorageItem item);
    IPersistentStorage update(IStorageItem item);
    IPersistentStorage snapshot(IStorageItem item);
    IPersistentStorage getSnapshot(IStorageItem item, int id);
    IPersistentStorage removeSnapshot(IStorageItem item, int id);
    int[] getSnapshotList(IStorageItem item);
}
