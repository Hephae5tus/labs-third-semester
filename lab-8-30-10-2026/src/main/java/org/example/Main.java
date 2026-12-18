package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.io.TextResourceReader;
import org.example.service.CapitalizeWordsService;
import org.example.service.FileMaskService;
import org.example.service.LetterOnlyTextService;

import java.util.List;

public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            String text = new TextResourceReader().readFromClasspath("sample-text.txt");
            demonstrateA7(text);
            demonstrateA19(text);
            demonstrateC7();
        } catch (Exception ex) {
            LOGGER.error("Error", ex);
        }
    }

    private static void demonstrateA7(String text) {
        LOGGER.info("=== Variant A, task 7: letters and spaces only ===");
        LetterOnlyTextService service = new LetterOnlyTextService();
        LOGGER.info("Original: {}", text.replace("\n", "\\n"));
        LOGGER.info("String:   {}", service.cleanWithString(text));
        LOGGER.info("Stream:   {}", service.cleanWithStream(text));
    }

    private static void demonstrateA19(String text) {
        LOGGER.info("=== Variant A, task 19: capitalize pure letter words ===");
        CapitalizeWordsService service = new CapitalizeWordsService();
        LOGGER.info("String: {}", service.capitalizeWithString(text));
        LOGGER.info("Stream: {}", service.capitalizeWithStream(text));
    }

    private static void demonstrateC7() {
        LOGGER.info("=== Variant C, task 7: file name mask ===");
        FileMaskService service = new FileMaskService();
        String mask = "lab-?-*.java";
        List<String> names = List.of(
                "lab-8-main.java",
                "lab-7-test.java",
                "readme.md",
                "lab-8-Main.JAVA"
        );

        for (String name : names) {
            LOGGER.info("{} vs '{}': string={}, stream={}",
                    name, mask, service.matchesWithString(name, mask), service.matchesWithStream(name, mask));
        }
        LOGGER.info("Filtered: {}", service.filterWithStream(names, mask));
    }
}
