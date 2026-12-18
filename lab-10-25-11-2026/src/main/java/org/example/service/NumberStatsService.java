package org.example.service;

import org.example.entity.LocaleNumberRecord;
import org.example.entity.NumberStats;
import org.example.exception.InvalidNumberRecordException;
import org.example.exception.NumberProcessingException;

import java.util.List;

public class NumberStatsService {

    public NumberStats calculate(List<LocaleNumberRecord> records) {
        if (records == null) {
            throw new InvalidNumberRecordException("Records list is null");
        }
        if (records.isEmpty()) {
            throw new InvalidNumberRecordException("Cannot calculate stats for an empty number list");
        }

        try {
            double sum = 0.0;
            for (LocaleNumberRecord record : records) {
                sum += record.getValue();
            }
            double average = sum / records.size();
            if (Double.isNaN(sum) || Double.isInfinite(sum)
                    || Double.isNaN(average) || Double.isInfinite(average)) {
                throw new NumberProcessingException("Sum/average overflow while aggregating numbers");
            }
            return new NumberStats(records, sum, average);
        } catch (OutOfMemoryError error) {
            throw new NumberProcessingException("Not enough memory while calculating stats", error);
        }
    }
}
