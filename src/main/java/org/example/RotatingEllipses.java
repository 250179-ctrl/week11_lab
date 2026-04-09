package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

public class RotatingEllipses extends Application {

    class EllipsePane extends Pane {

        @Override
        public void setWidth(double width) {
            super.setWidth(width);
            paintEllipses();
        }

        @Override
        public void setHeight(double height) {
            super.setHeight(height);
            paintEllipses();
        }

        private void paintEllipses() {
            getChildren().clear();
            double w = getWidth();
            double h = getHeight();
            for (int i = 0; i < 16; i++) {
                Ellipse e = new Ellipse();
                e.setCenterX(w / 2);
                e.setCenterY(h / 2);
                e.setRadiusX(w / 2 - 50);
                e.setRadiusY(h / 2 - 50);
                e.setFill(Color.WHITE);
                e.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
                e.setRotate(i * 180.0 / 16);
                getChildren().add(e);
            }
        }
    }

    @Override
    public void start(Stage primaryStage) {
        EllipsePane pane = new EllipsePane();
        pane.setPrefSize(500, 500);
        Scene scene = new Scene(pane);
        primaryStage.setTitle("Rotating Ellipses");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}