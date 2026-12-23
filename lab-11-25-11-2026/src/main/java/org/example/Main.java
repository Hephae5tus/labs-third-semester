package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.controller.GameController;
import org.example.model.GameBoard;
import org.example.repository.FileScoreRepository;
import org.example.service.ScoreService;
import org.example.view.MainView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.nio.file.Path;

public class Main extends Application {

    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    @Override
    public void start(Stage stage) {
        ScoreService scoreService = new ScoreService(new FileScoreRepository(Path.of("data", "scores.txt")));
        MainView view = new MainView(GameBoard.WIDTH, GameBoard.HEIGHT);
        GameController controller = new GameController(scoreService, view);

        double width = GameBoard.WIDTH * MainView.CELL;
        double height = GameBoard.HEIGHT * MainView.CELL + 50;
        Scene scene = new Scene(view.getRoot(), width, height);
        controller.bind(scene);

        stage.setTitle("Змейка");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
        LOGGER.info("Application started");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
