package com.example.battle;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SelectionScene {

    private final int SCENE_WIDTH = 800;
    private final int SCENE_HEIGHT = 600;

    private Scene scene;
    private Stage stage;

    public SelectionScene(Stage stage) {
        this.stage = stage;
        scene = createSelectionScene();

        
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
    }

    private Scene createSelectionScene() {

        StackPane root = new StackPane();
        root.setPrefSize(SCENE_WIDTH, SCENE_HEIGHT);

        
        try {
            Image bgImage = new Image(getClass().getResource("arena_bg.png").toExternalForm());
            ImageView bgView = new ImageView(bgImage);
            bgView.setPreserveRatio(false);
            bgView.fitWidthProperty().bind(root.widthProperty());
            bgView.fitHeightProperty().bind(root.heightProperty());
            root.getChildren().add(bgView);
        } catch(Exception ignored){}

        Label titleLabel = new Label("Character Selection");
        titleLabel.getStyleClass().add("title-text");

        ComboBox<String> player1Selection = new ComboBox<>();
        player1Selection.getItems().addAll("Warrior", "Mage", "Archer");
        player1Selection.setPromptText("Player 1");

        ComboBox<String> player2Selection = new ComboBox<>();
        player2Selection.getItems().addAll("Warrior", "Mage", "Archer");
        player2Selection.setPromptText("Player 2");

        HBox playersBox = new HBox(40, player1Selection, player2Selection);
        playersBox.setAlignment(Pos.CENTER);
        playersBox.getStyleClass().add("players-box");

        Button startButton = new Button("Start Game");
        startButton.getStyleClass().add("button");

        startButton.setOnAction(e -> {
            String p1 = player1Selection.getValue();
            String p2 = player2Selection.getValue();
            if (p1 == null) p1 = "Warrior";
            if (p2 == null) p2 = "Mage";

            GameScene gameScene = new GameScene(stage, p1, p2);
            stage.setScene(gameScene.getScene());
        });

        VBox vbox = new VBox(30, titleLabel, playersBox, startButton);
        vbox.setAlignment(Pos.CENTER);

        root.getChildren().add(vbox);

        return new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);
    }

    public Scene getScene() { return scene; }
}