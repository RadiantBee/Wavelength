package com.backend.wavelength.configuration;

import com.backend.wavelength.configuration.Intarface.ISecretConfigItem;

public class ConfigItemSecretString extends ConfigItemString implements ISecretConfigItem {
    public ConfigItemSecretString(String key, String value) {
        super(key, value);
    }

    @Override
    public ISecretConfigItem log() {
        String masked = (value == null || value.isEmpty()) ? "<empty>" : "****";
        System.out.println(key + "=" + masked);
        return this;
    }
}
