package com.example.battle;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public abstract class Fighter {

    private double x, y;
    private int health;
    private Weapon weapon;
    private Rectangle shape;
    private int direction = 1;

    public Fighter(double x, double y, Weapon weapon, Color color) {
        this.x = x;
        this.y = y;
        this.weapon = weapon;
        this.health = 100;

        shape = new Rectangle(40, 40, color);

        // Final fix: true position
        shape.setLayoutX(x);
        shape.setLayoutY(y);
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getHealth() { return health; }
    public Weapon getWeapon() { return weapon; }
    public Rectangle getShape() { return shape; }
    public int getDirection() { return direction; }

    protected void setX(double x) {
        this.x = x;
        shape.setLayoutX(x);
    }

    protected void setY(double y) {
        this.y = y;
        shape.setLayoutY(y);
    }

    public void setPosition(double x, double y) {
        setX(x);
        setY(y);
    }

    protected void setDirection(int dir) { this.direction = dir; }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
    }

    public abstract void moveUp();
    public abstract void moveDown();
    public abstract void moveLeft();
    public abstract void moveRight();
}
