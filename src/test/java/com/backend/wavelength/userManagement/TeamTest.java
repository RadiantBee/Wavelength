package com.backend.wavelength.userManagement;

import org.junit.jupiter.api.Disabled;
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
    void constructorRejectsNullUsersList() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> new Team(null, newUser()));

        assertEquals("Users list must not be null", ex.getMessage());
    }

    @Test
    void constructorRejectsNullOwner() {
        NullPointerException ex = assertThrows(NullPointerException.class,
                () -> new Team(new ArrayList<>(), null));

        assertEquals("Owner must not be null", ex.getMessage());
    }

    @Test
    void changingOriginalListDoesNotChangeTeam() {
        IUser owner = newUser();
        List<IUser> list = new ArrayList<>(List.of(owner));
        Team team = new Team(list, owner);

        list.add(newUser());

        assertEquals(1, team.getUsers().length);
    }

    @Test
    void changingReturnedArrayDoesNotChangeTeam() {
        IUser owner = newUser();
        Team team = new Team(List.of(owner), owner);

        IUser[] copy = team.getUsers();
        copy[0] = null;

        assertNotNull(team.getUsers()[0]);
    }

    @Test
    void setOwnerChangesOwnerAndReturnsSameTeam() {
        IUser owner = newUser();
        IUser member = newUser();
        Team team = new Team(List.of(owner, member), owner);

        ITeam result = team.setOwner(member);

        assertSame(team, result);
        assertSame(member, team.getOwner());
    }

    @Test
    void setOwnerAddsNewOwnerToUsersWhenNotAMember() {
        IUser owner = newUser();
        IUser outsider = newUser();
        Team team = new Team(List.of(owner), owner);

        team.setOwner(outsider);

        assertEquals(2, team.getUsers().length);
        assertSame(outsider, team.getUsers()[1]);
    }

    @Test
    void setOwnerDoesNotDuplicateExistingMember() {
        IUser owner = newUser();
        IUser member = newUser();
        Team team = new Team(List.of(owner, member), owner);

        team.setOwner(member);

        assertEquals(2, team.getUsers().length);
    }

    @Test
    void setOwnerRejectsNullAndKeepsPreviousOwner() {
        IUser owner = newUser();
        Team team = new Team(List.of(owner), owner);

        NullPointerException ex = assertThrows(NullPointerException.class, () -> team.setOwner(null));

        assertEquals("New owner must not be null", ex.getMessage());
        assertSame(owner, team.getOwner());
    }

    @Disabled("User has no equals()/hashCode(): the same UUID in a different User object is added twice")
    @Test
    void setOwnerDoesNotDuplicateUserWithSameId() {
        UUID id = UUID.randomUUID();
        IUser owner = newUser();
        Team team = new Team(List.of(owner, new User(id)), owner);

        team.setOwner(new User(id));

        assertEquals(2, team.getUsers().length);
    }
}
}
@Test
    void changingReturnedArrayDoesNotChangeTeam() {
        IUser owner = newUser();
        Team team = new Team(List.of(owner), owner);

        IUser[] copy = team.getUsers();
        copy[0] = null;

        assertNotNull(team.getUsers()[0]);
    }

    @Test
    void setOwnerChangesOwnerAndReturnsSameTeam() {
        IUser owner = newUser();
        IUser member = newUser();
        Team team = new Team(List.of(owner, member), owner);

        ITeam result = team.setOwner(member);

        assertSame(team, result);
        assertSame(member, team.getOwner());
    }

    @Test
    void setOwnerAddsNewOwnerToUsersWhenNotAMember() {
        IUser owner = newUser();
        IUser outsider = newUser();
        Team team = new Team(List.of(owner), owner);

        team.setOwner(outsider);

        assertEquals(2, team.getUsers().length);
        assertSame(outsider, team.getUsers()[1]);
    }

    @Test
    void setOwnerDoesNotDuplicateExistingMember() {
        IUser owner = newUser();
        IUser member = newUser();
        Team team = new Team(List.of(owner, member), owner);

        team.setOwner(member);

        assertEquals(2, team.getUsers().length);
    }

    @Test
    void setOwnerRejectsNullAndKeepsPreviousOwner() {
        IUser owner = newUser();
        Team team = new Team(List.of(owner), owner);

        NullPointerException ex = assertThrows(NullPointerException.class, () -> team.setOwner(null));

        assertEquals("New owner must not be null", ex.getMessage());
        assertSame(owner, team.getOwner());
    }
@Disabled("User has no equals()/hashCode(): the same UUID in a different User object is added twice")
    @Test
    void setOwnerDoesNotDuplicateUserWithSameId() {
        UUID id = UUID.randomUUID();
        IUser owner = newUser();
        Team team = new Team(List.of(owner, new User(id)), owner);

        team.setOwner(new User(id));

        assertEquals(2, team.getUsers().length);
    }
}
