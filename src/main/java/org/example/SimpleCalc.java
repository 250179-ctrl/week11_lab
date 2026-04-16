package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SimpleCalc extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        TextField num1Field=new TextField();
        TextField num2Field=new TextField();
        TextField resultField=new TextField();
        resultField.setEditable(false);

        Button button1=new Button("Calculate");
        Button button2=new Button("Clear");
        button1.setOnAction(e-> {
            try {
                double a=Double.parseDouble(num1Field.getText());
                double b=Double.parseDouble(num2Field.getText());
                resultField.setText(String.format("Sum: %.2f",a+b));
            }catch (Exception exception){
                resultField.setText("Invalid input!");
            }
        });
        button2.setOnAction(e->{
            num1Field.clear();
            num2Field.clear();
            resultField.clear();
        });

        GridPane g= new GridPane();
        g.setHgap(10);
        g.setVgap(10);

        g.add(new Label("Number 1"),0,0);
        g.add(num1Field,1,0);
        g.add(new Label("Number 2"),0,1);
        g.add(num2Field,1,1);
        g.add(button1,0,2);
        g.add(button2,1,2);
        g.add(new Label("Result"),0,3);
        g.add(resultField,1,3);

        stage.setScene(new Scene(g,300,200));
        stage.setTitle("Calculator");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
