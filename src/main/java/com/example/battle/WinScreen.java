package com.example.battle;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WinScreen {

    private Scene scene;

    public WinScreen(Stage stage, String winnerName) {

        Label winLabel = new Label("🔥 " + winnerName + " Wins! 🔥");
        winLabel.setStyle("""
                -fx-font-size: 40px; 
                -fx-text-fill: white; 
                -fx-font-weight: bold;
                """);

    
        String btnStyle = """
                -fx-font-size: 22px;
                -fx-font-weight: bold;
                -fx-text-fill: white;
                -fx-padding: 12 25;
                -fx-background-radius: 10;
                -fx-cursor: hand;
                """;

        Button playAgain = new Button("Play Again");
        playAgain.setStyle(btnStyle + "-fx-background-color: #28a745;"); // Green
        playAgain.setOnMouseEntered(e -> playAgain.setStyle(btnStyle + "-fx-background-color: #3ecf5a;"));
        playAgain.setOnMouseExited(e -> playAgain.setStyle(btnStyle + "-fx-background-color: #28a745;"));

        playAgain.setOnAction(e -> {
            SelectionScene sel = new SelectionScene(stage);
            stage.setScene(sel.getScene());
        });

        Button mainMenu = new Button("Return to Main Menu");
        mainMenu.setStyle(btnStyle + "-fx-background-color: #007bff;"); // Blue
        mainMenu.setOnMouseEntered(e -> mainMenu.setStyle(btnStyle + "-fx-background-color: #2398ff;"));
        mainMenu.setOnMouseExited(e -> mainMenu.setStyle(btnStyle + "-fx-background-color: #007bff;"));

        mainMenu.setOnAction(e -> {
            SelectionScene sel = new SelectionScene(stage);
            stage.setScene(sel.getScene());
        });

        VBox box = new VBox(30, winLabel, playAgain, mainMenu);
        box.setAlignment(Pos.CENTER);
        box.setStyle("-fx-background-color: #000000;");

        scene = new Scene(box, 1000, 650);
    }

    public Scene getScene() {
        return scene;
    }
}