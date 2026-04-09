package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class DiagonalLine extends Application {
    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        root.setPrefSize(400, 300);

        Line diagonal = new Line();
        diagonal.setStartX(0);
        diagonal.setStartY(0);
        diagonal.endXProperty().bind(root.widthProperty());
        diagonal.endYProperty().bind(root.heightProperty());
        diagonal.setStroke(Color.GREEN);
        diagonal.setStrokeWidth(3);

        root.getChildren().add(diagonal);

        Scene scene = new Scene(root);
        primaryStage.setTitle("Resize-Aware Diagonal Line");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
