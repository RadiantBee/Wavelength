package com.backend.wavelength.repositories;

import com.backend.wavelength.configuration.ConfigItemSecretString;
import com.backend.wavelength.repositories.intarface.IDatabaseConnection;
import com.backend.wavelength.repositories.intarface.IDatabaseItem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionPsql implements IDatabaseConnection {
    private final int port;
    private final String host;
    private final String database;
    private final ConfigItemSecretString username;
    private final ConfigItemSecretString password;
    private Connection connection;

    public DatabaseConnectionPsql(
            String host,
            int port,
            String database,
            ConfigItemSecretString username,
            ConfigItemSecretString password) {
        this.host = host;
        this.port = port;
        this.database = database;
        this.username = username;
        this.password = password;
    }


    public IDatabaseConnection connect() {
        try {
            if (connection != null && !connection.isClosed()) {
                return this;
            }
            String url = String.format("jdbc:postgresql://%s:%d/%s", host, port, database);
            this.connection = DriverManager.getConnection(
                    url,
                    username.getValue(),
                    password.getValue()
            );
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to PostgreSQL at " + host + ":" + port, e);
        }
        return this;
    }


    public IDatabaseConnection disconnect() {
        if (this.connection != null) {
            try {
                if (!this.connection.isClosed()) {
                    this.connection.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to disconnect from PostgreSQL", e);
            }
        }
        return this;
    }


    public Connection getConnection() {
        return connection;
    }

    @Override
    public IDatabaseConnection write(IDatabaseItem item) {
        if (item != null) {
            item.write();
        }
        return this;
    }

    @Override
    public IDatabaseConnection read(IDatabaseItem item) {
        if (item != null) {
            item.read();
        }
        return this;
    }

    @Override
    public IDatabaseConnection delete(IDatabaseItem item) {
        if (item != null) {
            item.delete();
        }
        return this;
    }
}