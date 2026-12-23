package org.example.model;

import org.example.service.NormalFoodStrategy;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameBoardTest {

    @Test
    void wallCollisionEndsGameAndKeepsHeadInside() {
        GameBoard board = new GameBoard(8, 8, new NormalFoodStrategy(new Random(1)));
        for (int i = 0; i < 10; i++) {
            board.tick();
        }
        assertTrue(board.isGameOver());
        Point head = board.getSnake().getHead();
        assertTrue(head.getX() >= 0 && head.getX() < 8 && head.getY() >= 0 && head.getY() < 8);
    }

    @Test
    void eatingFoodIncreasesScoreAndLength() {
        GameBoard board = new GameBoard(10, 10, new NormalFoodStrategy(new Random(2)));
        Point head = board.getSnake().getHead();
        board.setFood(new Food(head.move(1, 0)));
        int length = board.getSnake().length();
        board.tick();
        assertEquals(10, board.getScore());
        assertEquals(length + 1, board.getSnake().length());
        assertFalse(board.isGameOver());
    }

    @Test
    void eatingBonusFoodGivesMorePoints() {
        GameBoard board = new GameBoard(10, 10, new NormalFoodStrategy(new Random(3)));
        Point head = board.getSnake().getHead();
        board.setFood(new BonusFood(head.move(1, 0)));
        board.tick();
        assertEquals(20, board.getScore());
    }

    @Test
    void changeDirectionWorks() {
        GameBoard board = new GameBoard(10, 10, new NormalFoodStrategy(new Random(4)));
        board.changeDirection(Direction.UP);
        board.tick();
        assertTrue(board.getSnake().getHead().getY() < 5);
    }

    @Test
    void foodDoesNotAppearOnSnake() {
        GameBoard board = new GameBoard(10, 10, new NormalFoodStrategy(new Random(7)));
        assertFalse(board.getSnake().occupies(board.getFood().getPosition()));
    }
}
