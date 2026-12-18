package org.example.service;

import org.example.util.FileMaskRegex;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Variant C, task 7: check whether a file name matches a mask with {@code *} and {@code ?}.
 */
public class FileMaskService {

    /**
     * Solution via {@link String} / {@link Pattern} (mask → regex built with String API).
     */
    public boolean matchesWithString(String fileName, String mask) {
        validate(fileName, mask);
        Pattern pattern = FileMaskRegex.compile(mask, false);
        return pattern.matcher(fileName).matches();
    }

    /**
     * Solution via Stream API (mask → regex built with Stream, match via stream filter demo).
     */
    public boolean matchesWithStream(String fileName, String mask) {
        validate(fileName, mask);
        Pattern pattern = FileMaskRegex.compile(mask, true);
        return List.of(fileName).stream()
                .filter(name -> pattern.matcher(name).matches())
                .findAny()
                .isPresent();
    }

    /**
     * Filters a list of file names by mask using Stream + regex.
     */
    public List<String> filterWithStream(List<String> fileNames, String mask) {
        if (fileNames == null) {
            throw new IllegalArgumentException("File names must not be null");
        }
        if (mask == null) {
            throw new IllegalArgumentException("Mask must not be null");
        }
        Pattern pattern = FileMaskRegex.compile(mask, true);
        return fileNames.stream()
                .filter(name -> name != null && pattern.matcher(name).matches())
                .collect(Collectors.toList());
    }

    private void validate(String fileName, String mask) {
        if (fileName == null) {
            throw new IllegalArgumentException("File name must not be null");
        }
        if (mask == null) {
            throw new IllegalArgumentException("Mask must not be null");
        }
    }
}
