package org.example.factory;

import org.example.entity.Student;
import org.example.exception.InvalidStudentDataException;

public class StudentFactory {

    public Student create(String name, int age, double grade) {
        if (name == null || name.isBlank()) {
            throw new InvalidStudentDataException("Student name must not be blank");
        }
        if (age <= 0) {
            throw new InvalidStudentDataException("Student age must be positive: " + age);
        }
        if (grade < 0 || grade > 10) {
            throw new InvalidStudentDataException("Student grade must be in [0; 10]: " + grade);
        }
        return new Student(name.trim(), age, grade);
    }

    public Student fromCsvLine(String line) {
        if (line == null || line.isBlank()) {
            throw new InvalidStudentDataException("CSV line is empty");
        }
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new InvalidStudentDataException("Expected name,age,grade but got: " + line);
        }
        try {
            String name = parts[0].trim();
            int age = Integer.parseInt(parts[1].trim());
            double grade = Double.parseDouble(parts[2].trim());
            return create(name, age, grade);
        } catch (NumberFormatException ex) {
            throw new InvalidStudentDataException("Invalid number in line: " + line, ex);
        }
    }
}
