package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ColorMixer extends Application {

    @Override
    public void start(Stage stage) {

        double r = 0.3;
        double g = 0.5;
        double b = 0.8;

        Rectangle rect = new Rectangle(200, 200);
        rect.setFill(new Color(r, g, b, 1));

        Text redText = new Text("R: " + r);
        Text greenText = new Text("G: " + g);
        Text blueText = new Text("B: " + b);

        Text hexText = new Text("#4D80CC");
        hexText.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        VBox root = new VBox(8);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(rect, redText, greenText, blueText, hexText);

        Scene scene = new Scene(root, 300, 400);

        stage.setTitle("Color Mixer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
