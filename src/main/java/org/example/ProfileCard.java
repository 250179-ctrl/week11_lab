package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ProfileCard extends Application {
    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setPrefSize(400, 250);

        Label nameLabel = new Label("Ramiza Sabitova");
        nameLabel.setTextFill(Color.WHITE);
        nameLabel.setFont(Font.font("Arial", 18));
        HBox topBox = new HBox(nameLabel);
        topBox.setPadding(new Insets(12));
        topBox.setStyle("-fx-background-color: #2C3E50;");
        topBox.setAlignment(Pos.CENTER_LEFT);
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(new Label("Department:"), 0, 0);
        grid.add(new Label("Computer Science"), 1, 0);

        grid.add(new Label("Year:"), 0, 1);
        grid.add(new Label("2nd Year"), 1, 1);

        grid.add(new Label("GPA:"), 0, 2);
        grid.add(new Label("3.8"), 1, 2);

        Label uniLabel = new Label("New Uzbekistan University");
        uniLabel.setPadding(new Insets(8));
        uniLabel.setAlignment(Pos.CENTER);
        uniLabel.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        uniLabel.setMaxWidth(Double.MAX_VALUE);
        BorderPane.setAlignment(uniLabel, Pos.CENTER);

        root.setTop(topBox);
        root.setCenter(grid);
        root.setBottom(uniLabel);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Student Profile Card");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
