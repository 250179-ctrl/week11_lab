package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeyLogger extends Application {

    @Override
    public void start(Stage stage) {

        TextField field = new TextField();
        TextArea log = new TextArea();
        Button clear = new Button("Clear Log");

        log.setEditable(false);

        field.setOnKeyPressed(e -> {
            log.appendText("PRESSED: " + e.getCode() + "\n");
        });

        field.setOnKeyReleased(e -> {
            log.appendText("RELEASED: " + e.getCode() + "\n");
        });

        field.setOnKeyTyped(e -> {
            log.appendText("TYPED: " + e.getCharacter() + "\n");
        });

        clear.setOnAction(e -> log.clear());

        VBox root = new VBox(10, field, log, clear);

        Scene scene = new Scene(root, 420, 320);

        stage.setTitle("Key Logger");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
