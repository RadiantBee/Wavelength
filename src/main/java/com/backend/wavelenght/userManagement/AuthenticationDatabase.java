package com.example.auth;

import com.backend.wavelenght.repositories.intarface.IDatabaseConnection;
import com.backend.wavelenght.userManagement.IAuthentication;
import com.backend.wavelenght.userManagement.IUser;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AuthenticationDatabase implements IAuthentication {
    private final IDatabaseConnection database;
    private final Map<String, String> permissionMap;
    private final Set<UUID> authenticatedUserIds = ConcurrentHashMap.newKeySet();

    public AuthenticationDatabase(IDatabaseConnection database) {
        this.database = Objects.requireNonNull(database, "Database connection must not be null");
        this.permissionMap = new HashMap<>();
    }

    @Override
    public IAuthentication authenticateUser(IUser user) {
        Objects.requireNonNull(user, "User must not be null");
        authenticatedUserIds.add(user.getId());

        permissionMap.putIfAbsent(user.getId().toString(), "READ");
        return this;
    }

    @Override
    public boolean isAuthenticated(IUser user) {
        if (user == null) {
            return false;
        }
        return authenticatedUserIds.contains(user.getId());
    }

    @Override
    public Map<String, String> getPermissions(IUser user) {
        if (user == null || !isAuthenticated(user)) {
            return Collections.emptyMap();
        }
        String permission = permissionMap.getOrDefault(user.getId().toString(), "NONE");
        return Map.of("access", permission);
    }
}
