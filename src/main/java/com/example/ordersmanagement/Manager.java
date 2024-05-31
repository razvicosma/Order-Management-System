package com.example.ordersmanagement;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 This is the main entry point of the Orders Management application.
 It launches the JavaFX application by loading the main FXML file.
 This class sets up the initial stage, scene, and title for the application window.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class Manager extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Manager.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 400);
        stage.setTitle("Orders Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}