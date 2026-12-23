package org.example.view;

import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Window;

public class NewGameDialog extends Dialog<String> {

    public NewGameDialog(Window owner) {
        initOwner(owner);
        setTitle("Новая игра");
        setHeaderText("Введите имя игрока");

        TextField nameField = new TextField();
        nameField.setPromptText("Имя");
        getDialogPane().setContent(new VBox(8, new Label("Имя"), nameField));
        getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        setResultConverter(button -> button == ButtonType.OK ? nameField.getText() : null);
    }
}
