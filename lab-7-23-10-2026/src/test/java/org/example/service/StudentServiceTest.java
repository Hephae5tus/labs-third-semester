package org.example.service;

import org.example.entity.Student;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentServiceTest {

    private final StudentService service = new StudentService();

    private final Student[] students = {
            new Student("Boris", 21, 8.0),
            new Student("Anna", 18, 9.0),
            new Student("Maria", 19, 7.5),
            new Student("Alex", 20, 9.5)
    };

    @Test
    void customFiltersAndSorts() {
        List<Student> result = service.filterHighGradeAndSortByNameCustom(students);

        assertEquals(2, result.size());
        assertEquals("Alex", result.get(0).getName());
        assertEquals("Anna", result.get(1).getName());
    }

    @Test
    void builtinMatchesCustom() {
        List<Student> custom = service.filterHighGradeAndSortByNameCustom(students);
        List<Student> builtin = service.filterHighGradeAndSortByNameBuiltin(students);

        assertEquals(custom.size(), builtin.size());
        assertEquals(custom.get(0).getName(), builtin.get(0).getName());
        assertEquals(custom.get(1).getName(), builtin.get(1).getName());
    }
}
