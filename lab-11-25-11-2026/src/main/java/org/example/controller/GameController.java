package org.example.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.exception.InvalidPlayerNameException;
import org.example.model.Direction;
import org.example.model.GameBoard;
import org.example.service.NormalFoodStrategy;
import org.example.service.ScoreService;
import org.example.view.MainView;
import org.example.view.NewGameDialog;
import org.example.view.ScoresDialog;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Window;
import javafx.util.Duration;

public class GameController {

    private static final Logger LOGGER = LogManager.getLogger(GameController.class);
    private static final int DELAY_MS = 120;

    private final ScoreService scoreService;
    private final MainView view;

    private GameBoard board;
    private Timeline timeline;
    private String playerName;
    private boolean scoreSaved;

    public GameController(ScoreService scoreService, MainView view) {
        this.scoreService = scoreService;
        this.view = view;
    }

    public void bind(Scene scene) {
        view.getStartButton().setOnAction(event -> startGame(scene.getWindow()));
        view.getScoresButton().setOnAction(event -> showScores(scene.getWindow()));
        view.setBestScore(scoreService.bestScore());

        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (board == null) {
                return;
            }
            KeyCode code = event.getCode();
            if (code == KeyCode.UP) {
                board.changeDirection(Direction.UP);
                event.consume();
            } else if (code == KeyCode.DOWN) {
                board.changeDirection(Direction.DOWN);
                event.consume();
            } else if (code == KeyCode.LEFT) {
                board.changeDirection(Direction.LEFT);
                event.consume();
            } else if (code == KeyCode.RIGHT) {
                board.changeDirection(Direction.RIGHT);
                event.consume();
            }
        });
    }

    private void startGame(Window owner) {
        String name = new NewGameDialog(owner).showAndWait().orElse(null);
        if (name == null) {
            return;
        }
        try {
            scoreService.validatePlayerName(name);
        } catch (InvalidPlayerNameException ex) {
            showError(owner, ex.getMessage());
            LOGGER.warn("Invalid player name");
            return;
        }

        playerName = name.trim();
        scoreSaved = false;
        stopTimeline();
        board = new GameBoard(new NormalFoodStrategy());
        timeline = new Timeline(new KeyFrame(Duration.millis(DELAY_MS), event -> onTick(owner)));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
        view.render(board);
        view.getCanvas().requestFocus();
        LOGGER.info("Game started for {}", playerName);
    }

    private void showScores(Window owner) {
        new ScoresDialog(owner, scoreService.getTopScores()).showAndWait();
    }

    private void onTick(Window owner) {
        board.tick();
        view.render(board);
        if (board.isGameOver()) {
            stopTimeline();
            saveScoreOnce(owner);
        }
    }

    private void saveScoreOnce(Window owner) {
        if (scoreSaved) {
            return;
        }
        try {
            scoreService.addScore(playerName, board.getScore());
            view.setBestScore(scoreService.bestScore());
            scoreSaved = true;
        } catch (RuntimeException ex) {
            LOGGER.error("Cannot save score", ex);
            Platform.runLater(() -> showError(owner, "Не удалось сохранить результат"));
        }
    }

    private void showError(Window owner, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.initOwner(owner);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void stopTimeline() {
        if (timeline != null) {
            timeline.stop();
        }
    }
}
