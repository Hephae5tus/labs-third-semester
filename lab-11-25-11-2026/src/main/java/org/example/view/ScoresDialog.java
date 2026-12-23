package org.example.view;

import org.example.model.ScoreRecord;

import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.ListView;
import javafx.stage.Window;

import java.util.List;

public class ScoresDialog extends Dialog<Void> {

    public ScoresDialog(Window owner, List<ScoreRecord> scores) {
        initOwner(owner);
        setTitle("Рекорды");
        setHeaderText("Лучшие результаты");

        ListView<String> listView = new ListView<>();
        if (scores.isEmpty()) {
            listView.getItems().add("Пока нет записей");
        } else {
            for (ScoreRecord score : scores) {
                listView.getItems().add(score.toString());
            }
        }
        getDialogPane().setContent(listView);
        getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
    }
}
