package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class DraggableCircle extends Application {

    double offsetX, offsetY;

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();
        root.setPrefSize(500, 400);
        Circle circle = new Circle(250, 200, 40);
        circle.setFill(Color.CORAL);
        root.getChildren().add(circle);

        circle.setOnMousePressed(e -> {
            offsetX = e.getSceneX() - circle.getCenterX();
            offsetY = e.getSceneY() - circle.getCenterY();
        });

        circle.setOnMouseDragged(e -> {
            circle.setCenterX(e.getSceneX() - offsetX);
            circle.setCenterY(e.getSceneY() - offsetY);
            circle.setFill(Color.TOMATO);
        });

        circle.setOnMouseReleased(e -> {
            circle.setFill(Color.CORAL);
        });

        Scene scene = new Scene(root);

        stage.setTitle("Draggable Circle");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
