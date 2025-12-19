package com.example.battle;

import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameScene {

    private Scene scene;
    private AnchorPane layer;
    private AnimationTimer timer;

    private Fighter player1;
    private Fighter player2;

    private Rectangle p1HealthBar;
    private Rectangle p2HealthBar;

    private Label p1WeaponInfo;
    private Label p2WeaponInfo;

    private boolean isGameOver = false;
    private Stage stage;

    private List<Projectile> projectiles = new ArrayList<>();

    public GameScene(Stage stage, String p1Type, String p2Type) {

        this.stage = stage;

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #001f3f;");
        layer = new AnchorPane();
        root.getChildren().add(layer);

        layer.prefWidthProperty().bind(root.widthProperty());
        layer.prefHeightProperty().bind(root.heightProperty());

        scene = new Scene(root, 1000, 650);

        Weapon weapon1 = new pistol();
        Weapon weapon2 = new pistol();

        player1 = createFighter(p1Type, weapon1);
        player2 = createFighter(p2Type, weapon2);

        layer.getChildren().addAll(player1.getShape(), player2.getShape());

        p1HealthBar = new Rectangle(200, 15, Color.LIMEGREEN);
        p2HealthBar = new Rectangle(200, 15, Color.LIMEGREEN);
        layer.getChildren().addAll(p1HealthBar, p2HealthBar);

        p1WeaponInfo = new Label();
        p2WeaponInfo = new Label();

        p1WeaponInfo.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
        p2WeaponInfo.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
        layer.getChildren().addAll(p1WeaponInfo, p2WeaponInfo);

        scene.widthProperty().addListener((o, oldV, newV) -> positionUI());
        scene.heightProperty().addListener((o, oldV, newV) -> positionUI());
        positionUI();

        scene.setOnKeyPressed(event -> {
            if (isGameOver) return;

            switch(event.getCode()) {
                case W -> player1.moveUp();
                case S -> player1.moveDown();
                case A -> player1.moveLeft();
                case D -> player1.moveRight();
                case F -> shoot(player1);
                
                case UP -> player2.moveUp();
                case DOWN -> player2.moveDown();
                case LEFT -> player2.moveLeft();
                case RIGHT -> player2.moveRight();
                case L -> shoot(player2);
            }
        });

        // GAME LOOP
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateProjectiles();
                updateHealthBars();
                updateWeaponInfo();
                updateWeapons();
                checkGameOver();   
            }
        };
        timer.start();
    }

    private Fighter createFighter(String type, Weapon weapon) {
        return switch(type) {
            case "Mage" -> new Mage(0, 0, weapon);
            case "Archer" -> new Archer(0, 0, weapon);
            default -> new Warrior(0, 0, weapon);
        };
    }

    private void positionUI() {
        double w = scene.getWidth();
        double h = scene.getHeight();

        player1.setPosition(w * 0.15, h * 0.5);
        player2.setPosition(w * 0.85, h * 0.5);

        p1HealthBar.setLayoutX(w * 0.05);
        p1HealthBar.setLayoutY(20);

        p2HealthBar.setLayoutX(w * 0.75);
        p2HealthBar.setLayoutY(20);

        p1WeaponInfo.setLayoutX(w * 0.05);
        p1WeaponInfo.setLayoutY(45);

        p2WeaponInfo.setLayoutX(w * 0.75);
        p2WeaponInfo.setLayoutY(45);
    }

    private void shoot(Fighter p) {
        Weapon w = p.getWeapon();

        if (!w.canShoot()) return;

        double startX = p.getX() + (p.getDirection() == 1 ? 45 : -5);
        double startY = p.getY() + 20;

        Projectile proj = w.createProjectile(startX, startY, p.getDirection(), p);

        layer.getChildren().add(proj.getShape());
        projectiles.add(proj);

        w.reduceAmmo();
    }

    private void updateProjectiles() {
        Iterator<Projectile> itr = projectiles.iterator();

        while(itr.hasNext()) {
            Projectile pr = itr.next();
            pr.update();

            if (pr.getX() < 0 || pr.getX() > scene.getWidth()) {
                layer.getChildren().remove(pr.getShape());
                itr.remove();
                continue;
            }

            if (pr.getOwner() != player1 &&
                pr.getShape().getBoundsInParent().intersects(player1.getShape().getBoundsInParent())) {
                player1.takeDamage(pr.getDamage());
                layer.getChildren().remove(pr.getShape());
                itr.remove();
                continue;
            }

            if (pr.getOwner() != player2 &&
                pr.getShape().getBoundsInParent().intersects(player2.getShape().getBoundsInParent())) {
                player2.takeDamage(pr.getDamage());
                layer.getChildren().remove(pr.getShape());
                itr.remove();
            }
        }
    }

    private void updateHealthBars() {
        p1HealthBar.setWidth(player1.getHealth() * 2);
        p2HealthBar.setWidth(player2.getHealth() * 2);
    }

    private void updateWeaponInfo() {
        p1WeaponInfo.setText("Ammo: " + player1.getWeapon().getAmmo());
        p2WeaponInfo.setText("Ammo: " + player2.getWeapon().getAmmo());
    }

    private void updateWeapons() {
        checkReload(player1.getWeapon());
        checkReload(player2.getWeapon());
    }

    private void checkReload(Weapon w) {
        if (w.isReloading()) {
            long now = System.currentTimeMillis();
            if (now - w.reloadStart >= 3000) {
                w.reload();
                w.reloading = false;
            }
        }
    }

  
    private void checkGameOver() {
        if (isGameOver) return;

        if (player1.getHealth() <= 0) showWinScreen("Player 2");
        if (player2.getHealth() <= 0) showWinScreen("Player 1");
    }

    private void showWinScreen(String winner) {
        isGameOver = true;
        timer.stop();

        WinScreen win = new WinScreen(stage, winner);
        stage.setScene(win.getScene());
    }

    public Scene getScene() { return scene; }
}
