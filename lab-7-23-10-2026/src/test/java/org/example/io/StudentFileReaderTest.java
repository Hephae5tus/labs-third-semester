package org.example.io;

import org.example.entity.Student;
import org.example.factory.StudentFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StudentFileReaderTest {

    @Test
    void readsClasspathResource() {
        StudentFileReader reader = new StudentFileReader(new StudentFactory());
        Student[] students = reader.readFromClasspath("students.txt");

        assertEquals(8, students.length);
        assertTrue(students[0].getName().length() > 0);
    }
}
