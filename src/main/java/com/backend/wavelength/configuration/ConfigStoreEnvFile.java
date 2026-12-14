package com.backend.wavelength.configuration;

import com.backend.wavelength.configuration.Intarface.IConfigItem;
import com.backend.wavelength.configuration.Intarface.IConfigStore;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ConfigStoreEnvFile implements IConfigStore {
    private final HashMap<String, String> cache = new HashMap<>();
    private final Set<String> fileKeys = new HashSet<>();
    private final String envFile;

    public ConfigStoreEnvFile(String envFile) {
        this.envFile = envFile;
        readFile();
    }

    public void readFile() {
        cache.clear();
        fileKeys.clear();

        cache.putAll(System.getenv());

        Path path = Path.of(envFile);
        if (Files.exists(path)) {
            try {
                for (String line : Files.readAllLines(path)) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("#") || !line.contains("=")) {
                        continue;
                    }
                    String[] parts = line.split("=", 2);
                    String key = parts[0].trim();
                    String value = parts[1].trim().replaceAll("^\"|\"$", "");

                    fileKeys.add(key);
                    cache.putIfAbsent(key, value);
                }
            } catch (IOException e) {
                throw new RuntimeException("Couldn't read the file: " + envFile, e);
            }
        }
    }

    public void writeFile() {
        List<String> lines = new ArrayList<>();
        for (String key : fileKeys) {
            if (cache.containsKey(key) && cache.get(key) != null) {
                lines.add(key + "=" + cache.get(key));
            }
        }
        try {
            Files.write(Path.of(envFile), lines);
        } catch (IOException e) {
            throw new RuntimeException("Couldn't write the file: " + envFile, e);
        }
    }

    @Override
    public void read(IConfigItem item) {
        if (item instanceof ConfigItemString configItem) {
            String value = cache.get(configItem.getKey());
            configItem.setValue(value);
        }
    }

    @Override
    public void write(IConfigItem item) {
        if (item instanceof ConfigItemString configItem) {
            String key = configItem.getKey();
            cache.put(key, configItem.getValue());
            fileKeys.add(key);
            writeFile();
        }
    }

    @Override
    public void delete(IConfigItem item) {
        if (item instanceof ConfigItemString configItem) {
            String key = configItem.getKey();
            cache.remove(key);
            fileKeys.remove(key);
            configItem.delete();
            writeFile();
        }
    }

    @Override
    public void connect() {
        readFile();
    }

    @Override
    public void disconnect() {
        cache.clear();
        fileKeys.clear();
    }

    @Override
    public void reload() {
        readFile();
    }
}