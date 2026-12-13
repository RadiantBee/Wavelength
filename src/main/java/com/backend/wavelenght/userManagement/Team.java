package com.backend.wavelenght.userManagement;

import java.util.*;

public class Team implements ITeam {
    private final List<IUser> users;
    private IUser owner;

    public Team(List<IUser> users, IUser owner) {
        this.users = new ArrayList<>(Objects.requireNonNull(users, "Users list must not be null"));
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
        if (!users.contains(user)) {
            users.add(user);
        }
        return this;
    }
}
