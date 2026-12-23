package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.BonusFood;
import org.example.model.Food;
import org.example.model.Point;
import org.example.model.Snake;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NormalFoodStrategy implements FoodSpawnStrategy {

    private static final Logger LOGGER = LogManager.getLogger(NormalFoodStrategy.class);

    private final Random random;

    public NormalFoodStrategy() {
        this(new Random());
    }

    public NormalFoodStrategy(Random random) {
        this.random = random;
    }

    @Override
    public Food spawn(int width, int height, Snake snake) {
        Point point = freePoint(width, height, snake);
        Food food = random.nextInt(5) == 0 ? new BonusFood(point) : new Food(point);
        LOGGER.debug("Food spawned at {} for {} points", point, food.getPoints());
        return food;
    }

    private Point freePoint(int width, int height, Snake snake) {
        List<Point> free = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Point point = new Point(x, y);
                if (!snake.occupies(point)) {
                    free.add(point);
                }
            }
        }
        if (free.isEmpty()) {
            throw new IllegalStateException("No free cells for food");
        }
        return free.get(random.nextInt(free.size()));
    }
}
