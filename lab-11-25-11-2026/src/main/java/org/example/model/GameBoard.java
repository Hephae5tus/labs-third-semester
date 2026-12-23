package org.example.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.service.FoodSpawnStrategy;

import java.util.List;

public class GameBoard {

    public static final int WIDTH = 20;
    public static final int HEIGHT = 20;

    private static final Logger LOGGER = LogManager.getLogger(GameBoard.class);

    private final int width;
    private final int height;
    private final FoodSpawnStrategy foodSpawnStrategy;
    private Snake snake;
    private Food food;
    private int score;
    private boolean gameOver;

    public GameBoard(FoodSpawnStrategy foodSpawnStrategy) {
        this(WIDTH, HEIGHT, foodSpawnStrategy);
    }

    public GameBoard(int width, int height, FoodSpawnStrategy foodSpawnStrategy) {
        this.width = width;
        this.height = height;
        this.foodSpawnStrategy = foodSpawnStrategy;
        reset();
    }

    public void reset() {
        snake = new Snake(new Point(width / 2, height / 2), Direction.RIGHT);
        food = foodSpawnStrategy.spawn(width, height, snake);
        score = 0;
        gameOver = false;
    }

    public void changeDirection(Direction direction) {
        if (!gameOver) {
            snake.setDirection(direction);
            LOGGER.debug("Direction set to {}", snake.getDirection());
        }
    }

    public void tick() {
        if (gameOver) {
            return;
        }

        Point nextHead = snake.getHead().move(snake.getDirection().getDx(), snake.getDirection().getDy());
        boolean eating = food.occupies(nextHead);

        if (isOutside(nextHead) || hitsSnake(nextHead, eating)) {
            gameOver = true;
            LOGGER.info("Game over, score={}", score);
            return;
        }

        if (eating) {
            snake.grow();
        }
        snake.move();

        if (eating) {
            score += food.getPoints();
            LOGGER.debug("Food eaten, score={}", score);
            food = foodSpawnStrategy.spawn(width, height, snake);
        }
    }

    private boolean hitsSnake(Point nextHead, boolean eating) {
        List<Point> body = snake.getBody();
        int lastIndex = eating ? body.size() - 1 : body.size() - 2;
        for (int i = 0; i <= lastIndex; i++) {
            if (body.get(i).equals(nextHead)) {
                return true;
            }
        }
        return false;
    }

    private boolean isOutside(Point point) {
        return point.getX() < 0 || point.getY() < 0 || point.getX() >= width || point.getY() >= height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Snake getSnake() {
        return snake;
    }

    public Food getFood() {
        return food;
    }

    public void setFood(Food food) {
        this.food = food;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}
