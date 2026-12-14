package com.backend.wavelenght.userManagement;

import java.util.Map;

public interface IAuthentication {
    IAuthentication authenticateUser(IUser user);
    boolean isAuthenticated(IUser user);
    Map<String, String> getPermissions(IUser user);
}
