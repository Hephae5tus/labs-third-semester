package org.example.io;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.Student;
import org.example.exception.InvalidStudentDataException;
import org.example.factory.StudentFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StudentFileReader {

    private static final Logger LOGGER = LogManager.getLogger(StudentFileReader.class);

    private final StudentFactory factory;

    public StudentFileReader(StudentFactory factory) {
        this.factory = factory;
    }

    public Student[] readFromClasspath(String resourceName) {
        List<Student> students = new ArrayList<>();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream(resourceName)) {
            if (in == null) {
                throw new InvalidStudentDataException("Resource not found: " + resourceName);
            }
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.isBlank() || line.trim().startsWith("#")) {
                        continue;
                    }
                    students.add(factory.fromCsvLine(line));
                }
            }
        } catch (IOException ex) {
            LOGGER.error("Cannot read resource '{}'", resourceName, ex);
            throw new InvalidStudentDataException("Cannot read resource: " + resourceName, ex);
        }
        LOGGER.info("Loaded {} students from {}", students.size(), resourceName);
        return students.toArray(Student[]::new);
    }
}
