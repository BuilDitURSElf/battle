package com.example.battle;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        SelectionScene selectionScene = new SelectionScene(primaryStage);
        primaryStage.setTitle("Battle Arena Game");
        primaryStage.setScene(selectionScene.getScene());
        primaryStage.setWidth(1000);
        primaryStage.setHeight(650);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

