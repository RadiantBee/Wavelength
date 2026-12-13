package com.backend.wavelength.configuration;

import com.backend.wavelength.configuration.Intarface.IConfigItem;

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
    public void read() {

    }

    @Override
    public void write() {

    }

    @Override
    public void delete() {
        this.value = null;
    }
}
