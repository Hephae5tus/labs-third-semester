package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.entity.Student;
import org.example.factory.StudentFactory;
import org.example.functional.MyFunction;
import org.example.io.StudentFileReader;
import org.example.service.StringService;
import org.example.service.StudentService;
import org.example.service.TernaryOperatorService;

import java.util.List;
import java.util.function.Function;

public class Main {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        try {
            demonstrateTask7();
            demonstrateTask19();
            demonstrateTask31();
        } catch (Exception ex) {
            LOGGER.error("Error", ex);
        }
    }

    private static void demonstrateTask7() {
        LOGGER.info("=== Task 7: students with grade > 8, sorted by name ===");

        StudentFileReader reader = new StudentFileReader(new StudentFactory());
        Student[] students = reader.readFromClasspath("students.txt");

        StudentService service = new StudentService();

        LOGGER.info("Custom functional interfaces:");
        List<Student> custom = service.filterHighGradeAndSortByNameCustom(students);
        custom.forEach(student -> LOGGER.info("  {}", student));

        LOGGER.info("Builtin java.util.function:");
        List<Student> builtin = service.filterHighGradeAndSortByNameBuiltin(students);
        builtin.forEach(student -> LOGGER.info("  {}", student));
    }

    private static void demonstrateTask19() {
        LOGGER.info("=== Task 19: ternaryOperator ===");

        TernaryOperatorService service = new TernaryOperatorService();

        MyFunction<Integer, String> custom = service.ternaryOperatorCustom(
                value -> value % 2 == 0,
                value -> "even:" + value,
                value -> "odd:" + value
        );
        LOGGER.info("Custom: {} / {}", custom.apply(4), custom.apply(5));

        Function<Integer, String> builtin = service.ternaryOperatorBuiltin(
                value -> value % 2 == 0,
                value -> "even:" + value,
                value -> "odd:" + value
        );
        LOGGER.info("Builtin: {} / {}", builtin.apply(4), builtin.apply(5));

        Function<String, String> gradeLabel = service.ternaryOperatorBuiltin(
                text -> text.length() > 5,
                text -> "long:" + text,
                text -> "short:" + text
        );
        LOGGER.info("Builtin strings: {} / {}", gradeLabel.apply("hi"), gradeLabel.apply("functional"));
    }

    private static void demonstrateTask31() {
        LOGGER.info("=== Task 31: reverse string ===");

        StringService service = new StringService();
        String sample = "Lambda";

        LOGGER.info("Custom: {} -> {}", sample, service.reverseCustom(sample));
        LOGGER.info("Builtin: {} -> {}", sample, service.reverseBuiltin(sample));
    }
}
