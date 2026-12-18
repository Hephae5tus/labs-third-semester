package org.example.service;

import org.example.entity.LocaleNumberRecord;
import org.example.exception.InvalidNumberRecordException;
import org.example.exception.NumberOutOfRangeException;

import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class LocaleNumberParser {

    public LocaleNumberRecord parse(String localeTag, String rawValue) {
        if (localeTag == null || localeTag.isBlank()) {
            throw new InvalidNumberRecordException("Locale is blank");
        }
        if (rawValue == null || rawValue.isBlank()) {
            throw new InvalidNumberRecordException("Number value is blank for locale " + localeTag);
        }

        Locale locale = toLocale(localeTag);
        String trimmed = rawValue.trim();

        if (isNonFiniteToken(trimmed)) {
            throw new NumberOutOfRangeException(trimmed, Double.NaN);
        }

        double value = parseWithLocale(localeTag, locale, trimmed);
        validateRange(trimmed, value);
        return new LocaleNumberRecord(locale, trimmed, value);
    }

    public LocaleNumberRecord parseLine(String line, int lineNumber) {
        if (line == null || line.isBlank()) {
            throw new InvalidNumberRecordException("Empty record at line " + lineNumber);
        }
        int separator = line.indexOf('=');
        if (separator <= 0 || separator == line.length() - 1) {
            throw new InvalidNumberRecordException(
                    "Invalid record format at line " + lineNumber + ": expected locale=number, got '" + line + "'");
        }
        String localeTag = line.substring(0, separator).trim();
        String rawValue = line.substring(separator + 1).trim();
        try {
            return parse(localeTag, rawValue);
        } catch (InvalidNumberRecordException | NumberOutOfRangeException ex) {
            throw new InvalidNumberRecordException(ex.getMessage() + " (line " + lineNumber + ")", ex);
        }
    }

    private Locale toLocale(String localeTag) {
        try {
            Locale locale = Locale.forLanguageTag(localeTag.replace('_', '-'));
            if (locale.getLanguage().isEmpty()) {
                throw new InvalidNumberRecordException("Unsupported locale: " + localeTag);
            }
            return locale;
        } catch (InvalidNumberRecordException ex) {
            throw ex;
        } catch (RuntimeException ex) {
            throw new InvalidNumberRecordException("Unsupported locale: " + localeTag, ex);
        }
    }

    private double parseWithLocale(String localeTag, Locale locale, String rawValue) {
        DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance(locale);
        char decimalSeparator = symbols.getDecimalSeparator();
        char groupingSeparator = symbols.getGroupingSeparator();

        String normalized = rawValue
                .replace("\u00A0", String.valueOf(groupingSeparator))
                .replace("\u202F", String.valueOf(groupingSeparator));

        // Regular spaces are often typed instead of locale grouping separators.
        if (Character.isWhitespace(groupingSeparator) || groupingSeparator == '\u00A0') {
            normalized = normalized.replace(' ', groupingSeparator);
        }

        int decimalIndex = normalized.lastIndexOf(decimalSeparator);
        String integerPart = decimalIndex >= 0 ? normalized.substring(0, decimalIndex) : normalized;
        String fractionPart = decimalIndex >= 0 ? normalized.substring(decimalIndex + 1) : "";

        if (!fractionPart.isEmpty() && (fractionPart.indexOf(decimalSeparator) >= 0
                || fractionPart.indexOf(groupingSeparator) >= 0
                || fractionPart.indexOf(' ') >= 0)) {
            throw new InvalidNumberRecordException(
                    "Value '" + rawValue + "' is not a valid number for locale " + localeTag);
        }

        String plainInteger = integerPart
                .replace(String.valueOf(groupingSeparator), "")
                .replace(" ", "");
        if (plainInteger.isEmpty() || !plainInteger.matches("[+-]?\\d+")) {
            throw new InvalidNumberRecordException(
                    "Value '" + rawValue + "' is not a valid number for locale " + localeTag);
        }
        if (!fractionPart.isEmpty() && !fractionPart.matches("\\d+")) {
            throw new InvalidNumberRecordException(
                    "Value '" + rawValue + "' is not a valid number for locale " + localeTag);
        }

        String canonical = fractionPart.isEmpty() ? plainInteger : plainInteger + "." + fractionPart;
        try {
            return Double.parseDouble(canonical);
        } catch (NumberFormatException ex) {
            throw new InvalidNumberRecordException(
                    "Value '" + rawValue + "' is not a valid number for locale " + localeTag, ex);
        }
    }

    private boolean isNonFiniteToken(String rawValue) {
        String token = rawValue.replace(" ", "");
        return token.equalsIgnoreCase("Infinity")
                || token.equalsIgnoreCase("+Infinity")
                || token.equalsIgnoreCase("-Infinity")
                || token.equalsIgnoreCase("NaN");
    }

    private void validateRange(String rawValue, double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new NumberOutOfRangeException(rawValue, value);
        }
    }
}
