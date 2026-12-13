package com.backend.wavelength.userManagement;

import java.util.Map;

public class

AuthenticationDatabase implements IAuthentication {
    //private IDataBaseConnection database;
    private Map<String, String> permissionMap;
    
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
