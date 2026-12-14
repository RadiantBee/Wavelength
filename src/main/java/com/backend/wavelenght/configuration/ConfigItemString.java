package com.backend.wavelenght.configuration;

import com.backend.wavelenght.configuration.Intarface.IConfigItem;

public class ConfigItemString implements IConfigItem {
    protected String key;
    protected String value;

    public ConfigItemString(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() { return key; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    @Override
    public IConfigItem read() {
        return this;
    }

    @Override
    public IConfigItem write() {
        return this;
    }

    @Override
    public IConfigItem delete() {
        this.value = null;
        return this;
    }
}
