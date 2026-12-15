package com.backend.wavelength.userManagement;

public class Team implements ITeam {
    private IUser[] users;
    private IUser owner;

    @Override
    public IUser[] getUsers() {
        return (IUser[]) users;
    }

    @Override
    public IUser getOwner() {
        return (IUser) owner;
    }

    @Override
    public ITeam setOwner(IUser user) {
        this.owner = user;
        return this;
    }
}
