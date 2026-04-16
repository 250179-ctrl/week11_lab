package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ClickCounter extends Application {
    private int count=0;

    @Override
    public void start(Stage stage) throws Exception {
        Label label=new Label("Click: 0");
        label.setFont(Font.font("Arial", FontWeight.BOLD,24));

        Button button=new Button("Click me!");
        button.setOnAction(e ->{
            count++;
            label.setText("Clicks: "+count);
        });
        VBox root=new VBox(20,label,button);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 30;");
        Scene scene=new Scene(root,300,200);
        stage.setTitle("Click Counter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
