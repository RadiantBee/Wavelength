package com.backend.wavelength.userManagement;

public interface ITeam {
    IUser[] getUsers();
    IUser getOwner();
    ITeam setOwner(IUser user);
}
