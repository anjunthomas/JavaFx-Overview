package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.stage.StageStyle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;


import java.io.FileInputStream;
import java.io.IOException;

// this is the primary launch class, must extend the javafx.application.Application class
public class HelloApplication extends Application {

    // to implement the abstract start method of the Application class
    @Override
    public void start(Stage primaryStage) throws IOException { // this automatically creates the stage for me
        // when JavaFX application starts up, it creates a root stage object which is passed to the start(Stage primaryStage) method of the root class of application
        primaryStage.setTitle("My first JavaFX App");
        //primaryStage.initStyle(StageStyle.UNDECORATED); // getting rid of the title area
        primaryStage.initStyle(StageStyle.DECORATED);
        //primaryStage.initStyle(StageStyle.TRANSPARENT);
        //primaryStage.initStyle(StageStyle.UNIFIED);
        //primaryStage.initStyle(StageStyle.UTILITY);
        //primaryStage.setFullScreen(true); // may need a scene to show this in full screen

        Label label = new Label("Hello World, JavaFx !");
        //Scene scene = new Scene(label, 400, 200); // width and height parameters sets the width and height of the JavaFX window when it opened (changeable)
        //primaryStage.setScene(scene);
        //primaryStage.show(); // must call show this is what makes the application visible

        primaryStage.setOnCloseRequest((event) -> {
            System.out.println("Closing stage");
        });

        FileInputStream input = new FileInputStream("src/main/resources/images/bear.png");
        Image image = new Image(input);
        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(800);
        imageView.setFitHeight(800);
        imageView.setPreserveRatio(true);

        HBox hbox = new HBox(imageView);

        // add the button to the hbox, you could also initialize the HBox with multiple children at once
        //HBox hbox = new HBox(imageView, getCoffee, text);
        Button getCoffee = new Button("Coffee");
        getCoffee.setText("Click me if you dare!");

        hbox.getChildren().add(getCoffee);


        // hbox then width than height
        Text text = new Text();
        text.setText("This is the text to display");
        text.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        text.setFill(Color.YELLOW);
        hbox.getChildren().add(text);




        Scene scene = new Scene(hbox, 700, 800); // we put the hbox containing the image in here
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    public static void main(String[] args) {
        launch();
    }
}