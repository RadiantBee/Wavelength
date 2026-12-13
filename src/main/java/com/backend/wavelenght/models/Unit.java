package com.backend.wavelenght.models;

public enum Unit {
    NONE("", ""), SECOND("s", ""), MILLISECOND("s", "m"),
    VOLT("V", ""), MILLIVOLT("V", "m"), AMPERE("A", ""),
    HERTZ("Hz", ""), CELSIUS("°C", "");

    private final String unit;
    private final String prefix;

    Unit(String unit, String prefix) {
        this.unit = unit;
        this.prefix = prefix;
    }

    public String getUnit() { return unit; }
    public String getPrefix() { return prefix; }
}
