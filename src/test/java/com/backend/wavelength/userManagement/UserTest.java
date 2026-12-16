package com.backend.wavelength.userManagement;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void getIdReturnsTheIdPassedToConstructor() {
        UUID id = UUID.randomUUID();

        User user = new User(id);

        assertEquals(id, user.getId());
    }

    @Test
    void constructorRejectsNullId() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> new User(null));

        assertEquals("User id must not be null", ex.getMessage());
    }

    @Test
    void userCanBeUsedThroughIUserInterface() {
        UUID id = UUID.randomUUID();

        IUser user = new User(id);

        assertEquals(id, user.getId());
    }
}
