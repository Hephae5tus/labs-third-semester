package org.example.io;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextFileWriter {

    private static final Logger LOGGER = LogManager.getLogger(TextFileWriter.class);

    public void write(Path path, String content) {
        try {
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(path, content, StandardCharsets.UTF_8);
            LOGGER.info("Wrote file '{}' ({} chars)", path.toAbsolutePath(), content.length());
        } catch (IOException ex) {
            throw new IllegalStateException("Cannot write file: " + path, ex);
        }
    }
}
