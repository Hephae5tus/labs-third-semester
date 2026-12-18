package org.example.io;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextFileReader {

    private static final Logger LOGGER = LogManager.getLogger(TextFileReader.class);

    public String readFromClasspath(String resourceName) {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new IllegalArgumentException("Resource not found: " + resourceName);
            }
            String text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            LOGGER.info("Read classpath resource '{}' ({} chars)", resourceName, text.length());
            return text;
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read resource: " + resourceName, ex);
        }
    }

    public String readFromPath(Path path) {
        try {
            String text = Files.readString(path, StandardCharsets.UTF_8);
            LOGGER.info("Read file '{}' ({} chars)", path, text.length());
            return text;
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot read file: " + path, ex);
        }
    }
}
