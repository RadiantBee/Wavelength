package com.backend.wavelength.userManagement;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    private IUser newUser() {
        return new User(UUID.randomUUID());
    }

    @Test
    void constructorStoresOwnerAndUsers() {
        IUser owner = newUser();
        IUser member = newUser();

        Team team = new Team(List.of(owner, member), owner);

        assertSame(owner, team.getOwner());
        assertEquals(2, team.getUsers().length);
    }

    @Test
    void constructorRejectsNullOwner() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> new Team(new ArrayList<>(), null));

        assertEquals("Owner must not be null", ex.getMessage());
    }
}
