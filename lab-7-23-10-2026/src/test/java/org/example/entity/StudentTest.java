package org.example.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentTest {

    @Test
    void storesFields() {
        Student student = new Student("Anna", 18, 9.0);

        assertEquals("Anna", student.getName());
        assertEquals(18, student.getAge());
        assertEquals(9.0, student.getGrade());
    }
}
