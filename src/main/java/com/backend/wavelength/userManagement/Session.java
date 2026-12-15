package com.backend.wavelength.userManagement;

import com.backend.wavelength.userManagement.IAuthentication;
import com.backend.wavelength.userManagement.ISession;
import com.backend.wavelength.userManagement.IUser;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@Scope("prototype")
public class Session implements ISession {

    private IAuthentication authentication;
    private IUser currentUser;
    private boolean open;

    @Override
    public ISession authenticate(IAuthentication auth) {
        this.authentication = Objects.requireNonNull(auth, "Authentication must not be null");
        if (this.currentUser != null) {
            this.authentication.authenticateUser(this.currentUser);
        }
        return this;
    }

    @Override
    public ISession open() {
        this.open = true;
        return this;
    }

    @Override
    public ISession close() {
        this.open = false;
        this.currentUser = null;
        return this;
    }

    @Override
    public ISession associate(IUser user) {
        this.currentUser = Objects.requireNonNull(user, "User must not be null");
        if (this.authentication != null) {
            this.authentication.authenticateUser(user);
        }
        return this;
    }

    public boolean isOpen() {
        return open;
    }

    public IUser getCurrentUser() {
        return currentUser;
    }
}
