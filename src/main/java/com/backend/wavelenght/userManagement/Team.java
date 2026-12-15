package com.backend.wavelenght.userManagement;

import java.util.*;

import com.backend.wavelenght.userManagement.ITeam;

public class Team implements ITeam {
    private IUser[] users;
    private IUser owner;

    public Team(List<IUser> users, IUser owner) {
        this.users = Arrays.copyOf(users, users.length);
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
