package org.example.entity;

import java.util.Collections;
import java.util.List;

public class NumberStats {

    private final List<LocaleNumberRecord> records;
    private final double sum;
    private final double average;

    public NumberStats(List<LocaleNumberRecord> records, double sum, double average) {
        this.records = List.copyOf(records);
        this.sum = sum;
        this.average = average;
    }

    public List<LocaleNumberRecord> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public double getSum() {
        return sum;
    }

    public double getAverage() {
        return average;
    }

    public int size() {
        return records.size();
    }
}
