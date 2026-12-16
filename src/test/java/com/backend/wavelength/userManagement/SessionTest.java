package com.backend.wavelength.userManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

class SessionTest {

    private Session session;
    private IAuthentication auth;
    private IUser user;

    @BeforeEach
    void setUp() {
        session = new Session();
        auth = mock(IAuthentication.class);
        user = new User(UUID.randomUUID());
    }

    @Test
    void newSessionIsClosedAndHasNoUser() {
        assertFalse(session.isOpen());
        assertNull(session.getCurrentUser());
    }

    @Test
    void openMarksSessionAsOpen() {
        session.open();

        assertTrue(session.isOpen());
    }

    @Test
    void closeMarksSessionAsClosedAndForgetsUser() {
        session.open();
        session.associate(user);

        session.close();

        assertFalse(session.isOpen());
        assertNull(session.getCurrentUser());
    }
@Test
    void associateStoresUser() {
        session.associate(user);

        assertSame(user, session.getCurrentUser());
    }

    @Test
    void associateRejectsNullUser() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> session.associate(null));

        assertEquals("User must not be null", ex.getMessage());
    }

    @Test
    void authenticateRejectsNullAuthentication() {
        NullPointerException ex = assertThrows(NullPointerException.class, () -> session.authenticate(null));

        assertEquals("Authentication must not be null", ex.getMessage());
    }

    @Test
    void associateAfterAuthenticateAuthenticatesTheUser() {
        session.authenticate(auth);

        session.associate(user);

        verify(auth).authenticateUser(user);
    }

    @Test
    void authenticateAfterAssociateAuthenticatesTheCurrentUser() {
        session.associate(user);

        session.authenticate(auth);

        verify(auth).authenticateUser(user);
    }

    @Test
    void authenticateWithoutUserDoesNotAuthenticateAnyone() {
        session.authenticate(auth);

        verify(auth, never()).authenticateUser(any());
    }

    @Test
    void methodsReturnTheSameSessionForChaining() {
        assertSame(session, session.open());
        assertSame(session, session.associate(user));
        assertSame(session, session.authenticate(auth));
        assertSame(session, session.close());
    }
}
