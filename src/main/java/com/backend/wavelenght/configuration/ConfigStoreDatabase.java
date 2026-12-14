package com.backend.wavelenght.configuration;

import com.backend.wavelenght.configuration.Intarface.IConfigItem;
import com.backend.wavelenght.configuration.Intarface.IConfigStore;
import com.backend.wavelenght.repositories.DatabaseConnectionPsql;
import com.backend.wavelenght.repositories.intarface.IDatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConfigStoreDatabase implements IConfigStore {
    private final IDatabaseConnection database;

    public ConfigStoreDatabase(IDatabaseConnection database) {
        this.database = database;
    }

    @Override
    public IConfigStore connect() {
        database.connect();
        Connection conn = getSqlConnection();
        String createTableSql = """
                CREATE TABLE IF NOT EXISTS app_config (
                    config_key VARCHAR(255) PRIMARY KEY,
                    config_value TEXT
                )
                """;
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSql);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize app_config table", e);
        }
        return this;
    }

    @Override
    public IConfigStore disconnect() {
        database.disconnect();
        return this;
    }

    @Override
    public IConfigStore reload() {
        disconnect();
        connect();
        return this;
    }

    @Override
    public IConfigStore read(IConfigItem item) {
        if (item instanceof ConfigItemString configItem) {
            Connection conn = getSqlConnection();
            String sql = "SELECT config_value FROM app_config WHERE config_key = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, configItem.getKey());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        configItem.setValue(rs.getString("config_value"));
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Failed to read config key: " + configItem.getKey(), e);
            }
        }
        return this;
    }

    @Override
    public IConfigStore write(IConfigItem item) {
        if (item instanceof ConfigItemString configItem) {
            Connection conn = getSqlConnection();
            String sql = """
                    INSERT INTO app_config (config_key, config_value)
                    VALUES (?, ?)
                    ON CONFLICT (config_key)
                    DO UPDATE SET config_value = EXCLUDED.config_value
                    """;
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, configItem.getKey());
                ps.setString(2, configItem.getValue());
                ps.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to write config key: " + configItem.getKey(), e);
            }
        }
        return this;
    }

    @Override
    public IConfigStore delete(IConfigItem item) {
        if (item instanceof ConfigItemString configItem) {
            Connection conn = getSqlConnection();
            String sql = "DELETE FROM app_config WHERE config_key = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, configItem.getKey());
                ps.executeUpdate();
                configItem.delete();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to delete config key: " + configItem.getKey(), e);
            }
        }
        return this;
    }

    private Connection getSqlConnection() {
        if (database instanceof DatabaseConnectionPsql psql && psql.getConnection() != null) {
            return psql.getConnection();
        }
        throw new IllegalStateException("Database connection is not initialized or not PostgreSQL");
    }
}