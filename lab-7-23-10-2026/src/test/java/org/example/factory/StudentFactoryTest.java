package org.example.factory;

import org.example.entity.Student;
import org.example.exception.InvalidStudentDataException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentFactoryTest {

    private final StudentFactory factory = new StudentFactory();

    @Test
    void fromCsvLine() {
        Student student = factory.fromCsvLine("Alex,20,9.5");

        assertEquals("Alex", student.getName());
        assertEquals(20, student.getAge());
        assertEquals(9.5, student.getGrade());
    }

    @Test
    void rejectsInvalidGrade() {
        assertThrows(InvalidStudentDataException.class, () -> factory.create("Alex", 20, 11));
    }

    @Test
    void rejectsBadCsv() {
        assertThrows(InvalidStudentDataException.class, () -> factory.fromCsvLine("only-name"));
    }
}
