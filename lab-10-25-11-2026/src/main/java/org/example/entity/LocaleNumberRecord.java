package org.example.entity;

import java.util.Locale;

public class LocaleNumberRecord {

    private final Locale locale;
    private final String rawValue;
    private final double value;

    public LocaleNumberRecord(Locale locale, String rawValue, double value) {
        this.locale = locale;
        this.rawValue = rawValue;
        this.value = value;
    }

    public Locale getLocale() {
        return locale;
    }

    public String getRawValue() {
        return rawValue;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "LocaleNumberRecord{locale=" + locale
                + ", raw='" + rawValue
                + "', value=" + value + '}';
    }
}
