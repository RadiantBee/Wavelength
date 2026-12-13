package com.backend.wavelength.userManagement;

public interface ISession {
    ISession authenticate(IAuthentication auth);
    ISession open();
    ISession close();
    ISession associate(IUser user);
}
