package org.example.service;

import org.example.entity.Student;
import org.example.functional.MyComparator;
import org.example.functional.MyPredicate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class StudentService {

    private static final double HIGH_GRADE = 8.0;

    /**
     * Task 7 — custom functional interfaces: filter grade &gt; 8, then sort by name.
     */
    public List<Student> filterHighGradeAndSortByNameCustom(Student[] students) {
        MyPredicate<Student> highGrade = student -> student.getGrade() > HIGH_GRADE;
        MyComparator<Student> byName = (left, right) -> left.getName().compareToIgnoreCase(right.getName());

        List<Student> filtered = new ArrayList<>();
        for (Student student : students) {
            if (highGrade.test(student)) {
                filtered.add(student);
            }
        }
        filtered.sort(byName::compare);
        return filtered;
    }

    /**
     * Task 7 — java.util.function: Predicate + Comparator + Stream API.
     */
    public List<Student> filterHighGradeAndSortByNameBuiltin(Student[] students) {
        Predicate<Student> highGrade = student -> student.getGrade() > HIGH_GRADE;
        Comparator<Student> byName = Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER);

        return Arrays.stream(students)
                .filter(highGrade)
                .sorted(byName)
                .collect(Collectors.toList());
    }
}
