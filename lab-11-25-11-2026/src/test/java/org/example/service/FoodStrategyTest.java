package org.example.service;

import org.example.model.Food;
import org.example.model.Point;
import org.example.model.Snake;
import org.example.model.Direction;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FoodStrategyTest {

    @Test
    void spawnedFoodIsNotOnSnake() {
        Snake snake = new Snake(new Point(5, 5), Direction.RIGHT);
        Food food = new NormalFoodStrategy(new Random(7)).spawn(10, 10, snake);
        assertFalse(snake.occupies(food.getPosition()));
        assertTrue(food.getPoints() > 0);
    }
}
