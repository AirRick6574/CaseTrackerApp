package org.openjfx;

import java.io.FileInputStream;

import java.io.FileInputStream; 
import java.io.FileNotFoundException; 
import javafx.application.Application; 
import javafx.scene.Group; 
import javafx.scene.Scene; 
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage; 
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class mainJavaFx extends Application {

    

    public static void main(String[] args) {
        launch(args); // Launch the JavaFX application (static method)
        //can also write as Application.launch(args);
    }
    
    
    //Necessary to start application. 
	@Override
	public void start(Stage primaryStage) throws Exception {
		//Uses primary stage as inheritance, transfers over
		
		//How to create a new stage
		//Stage stageName = new Stage()
		Group root = new Group();
		Scene scene = new Scene(root, Color.BLACK); //scenes need at least a root node (must be passed)
		//Root nodes are like layout managers
		
		
		//Add Image
		Image icon = new Image("TestImage.jpg"); //define Image
		
		//Set Application Icon
		primaryStage.getIcons().add(icon);
		primaryStage.setTitle("Stage Demo Program Peters");
		
		//Change Size (Can be chosen to be resizeable or not)
		primaryStage.setWidth(420);
		primaryStage.setHeight(420);
		primaryStage.setResizable(false); //cannot resize anymore
		
		//Set Computer Location on start
		primaryStage.setX(50);
		primaryStage.setY(50);
		
		//Can set FullScreen 
		primaryStage.setFullScreen(true);
		
		//Change Exist Screen Combo and Display Text
		primaryStage.setFullScreenExitHint("UR MOM LOLLLLLLL (Q to leave btw)");
		primaryStage.setFullScreenExitKeyCombination(KeyCombination.valueOf("q"));
		
		primaryStage.setScene(scene);
		primaryStage.show(); // shows stage
	}
}