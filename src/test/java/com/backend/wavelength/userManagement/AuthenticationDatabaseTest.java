package com.backend.wavelength.userManagement;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class AuthenticationDatabaseTest {

    private final IUser user = new User(UUID.randomUUID());

    @Test
    void authenticateUserReturnsTheSameInstanceForChaining() {
        AuthenticationDatabase auth = new AuthenticationDatabase();

        assertSame(auth, auth.authenticateUser(user));
    }

    @Disabled("AuthenticationDatabase is still a stub: isAuthenticated always returns false (FR.1.2)")
    @Test
    void authenticatedUserIsReportedAsAuthenticated() {
        AuthenticationDatabase auth = new AuthenticationDatabase();

        auth.authenticateUser(user);

        assertTrue(auth.isAuthenticated(user));
    }

    @Disabled("AuthenticationDatabase is still a stub: getPermissions always returns null")
    @Test
    void permissionsAreNeverNull() {
        AuthenticationDatabase auth = new AuthenticationDatabase();

        assertNotNull(auth.getPermissions(user));
    }
}
