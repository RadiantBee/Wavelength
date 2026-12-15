package com.backend.wavelength.userManagement;

import com.backend.wavelength.repositories.intarface.IDatabaseConnection;

import java.util.Map;

public class AuthenticationDatabase implements IAuthentication {
    private IDatabaseConnection database;
    private Map<String, String> permissionMap;

    public AuthenticationDatabase() {
    }

    public AuthenticationDatabase(IDatabaseConnection database) {
        this.database = database;
    }

    @Override
    public IAuthentication authenticateUser(IUser user) {
        return this;
    }

    @Override
    public boolean isAuthenticated(IUser user) {
        return false;
    }

    @Override
    public Map<String, String> getPermissions(IUser user) {
        return null;
    }
}
