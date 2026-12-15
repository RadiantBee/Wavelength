package com.backend.wavelength.userManagement;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Team implements ITeam {
    private IUser[] users;
    private IUser owner;

    public Team(List<IUser> users, IUser owner) {
        Objects.requireNonNull(users, "Users list must not be null");
        this.users = users.toArray(new IUser[0]);
        this.owner = Objects.requireNonNull(owner, "Owner must not be null");
    }

    @Override
    public IUser[] getUsers() {
        return Arrays.copyOf(users, users.length);
    }

    @Override
    public IUser getOwner() {
        return owner;
    }

    @Override
    public ITeam setOwner(IUser user) {
        this.owner = Objects.requireNonNull(user, "New owner must not be null");
        if (Arrays.stream(users).noneMatch(existing -> Objects.equals(existing, user))) {
            users = Arrays.copyOf(users, users.length + 1);
            users[users.length - 1] = user;
        }
        return this;
    }
}
