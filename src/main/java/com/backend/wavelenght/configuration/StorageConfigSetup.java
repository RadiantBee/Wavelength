package com.backend.wavelenght.configuration;

import com.backend.wavelenght.configuration.Intarface.IConfigStore;
import com.backend.wavelenght.repositories.DatabaseConnectionPsql;
import com.backend.wavelenght.repositories.intarface.IDatabaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StorageConfigSetup {

    @Bean
    public IConfigStore envConfigStore() {
        ConfigStoreEnvFile env = new ConfigStoreEnvFile(".env");
        env.connect();
        return env;
    }

    @Bean
    public IConfigStore databaseConfigStore(IConfigStore envConfigStore) {
        ConfigItemString host = new ConfigItemString("DB_HOST", "localhost");
        ConfigItemString port = new ConfigItemString("DB_PORT", "5432");
        ConfigItemString dbName = new ConfigItemString("DB_NAME", "wavelenght");
        ConfigItemSecretString user = new ConfigItemSecretString("DB_USER", "wavelenght");
        ConfigItemSecretString pass = new ConfigItemSecretString("DB_PASS", "wavelenght");


        readIfPresent(envConfigStore, host);
        readIfPresent(envConfigStore, port);
        readIfPresent(envConfigStore, dbName);
        readIfPresent(envConfigStore, user);
        readIfPresent(envConfigStore, pass);

        IDatabaseConnection db = new DatabaseConnectionPsql(
                host.getValue(),
                Integer.parseInt(port.getValue()),
                dbName.getValue(),
                user,
                pass
        );

        ConfigStoreDatabase dbStore = new ConfigStoreDatabase(db);
        dbStore.connect();
        return dbStore;
    }

    private void readIfPresent(IConfigStore store, ConfigItemString item) {
        String defaultVal = item.getValue();
        store.read(item);
        if (item.getValue() == null) {
            item.setValue(defaultVal);
        }
    }
}