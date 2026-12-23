package org.example.view;

import org.example.model.BonusFood;
import org.example.model.Food;
import org.example.model.GameBoard;
import org.example.model.Point;
import org.example.model.Snake;

import javafx.geometry.Insets;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

public class MainView {

    public static final int CELL = 24;

    private final BorderPane root = new BorderPane();
    private final Canvas canvas;
    private final Label scoreLabel = new Label("Счёт: 0");
    private final Label bestLabel = new Label("Рекорд: 0");
    private final Button startButton = new Button("Начать игру");
    private final Button scoresButton = new Button("Рекорды");

    public MainView(int width, int height) {
        canvas = new Canvas(width * CELL, height * CELL);
        canvas.setFocusTraversable(true);
        startButton.setFocusTraversable(false);
        scoresButton.setFocusTraversable(false);

        HBox topBar = new HBox(16, startButton, scoresButton, scoreLabel, bestLabel);
        topBar.setPadding(new Insets(8));

        root.setTop(topBar);
        root.setCenter(canvas);
        drawEmpty(width, height);
    }

    public BorderPane getRoot() {
        return root;
    }

    public Button getStartButton() {
        return startButton;
    }

    public Button getScoresButton() {
        return scoresButton;
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public void setBestScore(int bestScore) {
        bestLabel.setText("Рекорд: " + bestScore);
    }

    public void render(GameBoard board) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.web("#1e1e1e"));
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        gc.setStroke(Color.web("#333333"));
        for (int x = 0; x <= board.getWidth(); x++) {
            gc.strokeLine(x * CELL, 0, x * CELL, canvas.getHeight());
        }
        for (int y = 0; y <= board.getHeight(); y++) {
            gc.strokeLine(0, y * CELL, canvas.getWidth(), y * CELL);
        }

        Food food = board.getFood();
        gc.setFill(food instanceof BonusFood ? Color.GOLD : Color.TOMATO);
        drawCell(gc, food.getPosition());

        Snake snake = board.getSnake();
        boolean head = true;
        for (Point point : snake.getBody()) {
            gc.setFill(head ? Color.LIMEGREEN : Color.FORESTGREEN);
            drawCell(gc, point);
            head = false;
        }

        scoreLabel.setText("Счёт: " + board.getScore());
    }

    private void drawEmpty(int width, int height) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.web("#1e1e1e"));
        gc.fillRect(0, 0, width * CELL, height * CELL);
    }

    private void drawCell(GraphicsContext gc, Point point) {
        gc.fillRoundRect(point.getX() * CELL + 2, point.getY() * CELL + 2, CELL - 4, CELL - 4, 6, 6);
    }
}
