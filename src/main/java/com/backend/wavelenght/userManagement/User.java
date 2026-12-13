package com.backend.wavelenght.userManagement;

import java.util.Objects;
import java.util.UUID;

public class User implements IUser {
    private final UUID id;

    public User(UUID id) {
        this.id = Objects.requireNonNull(id, "User id must not be null");
    }

    @Override
    public UUID getId() {
        return id;
    }
}
