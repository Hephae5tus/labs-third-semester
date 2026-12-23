package org.example.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SnakeTest {

    @ParameterizedTest
    @CsvSource({
            "RIGHT, 6, 5",
            "LEFT, 4, 5",
            "UP, 5, 4",
            "DOWN, 5, 6"
    })
    void movesInDirection(Direction direction, int expectedX, int expectedY) {
        Snake snake = new Snake(new Point(5, 5), direction);
        snake.move();
        assertEquals(new Point(expectedX, expectedY), snake.getHead());
    }

    @Test
    void ignoresReverseDirection() {
        Snake snake = new Snake(new Point(5, 5), Direction.RIGHT);
        snake.setDirection(Direction.LEFT);
        assertEquals(Direction.RIGHT, snake.getDirection());
    }

    @Test
    void growsAfterEat() {
        Snake snake = new Snake(new Point(5, 5), Direction.RIGHT);
        int before = snake.length();
        snake.grow();
        snake.move();
        assertEquals(before + 1, snake.length());
    }

    @Test
    void occupiesBody() {
        Snake snake = new Snake(new Point(5, 5), Direction.RIGHT);
        assertTrue(snake.occupies(new Point(5, 5)));
        assertFalse(snake.occupies(new Point(0, 0)));
    }
}
