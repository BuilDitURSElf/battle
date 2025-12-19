package com.example.battle;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Projectile {

    private double x, y;
    private double speed;
    private int damage;
    private double direction;

    private Fighter owner;
    private Circle shape;

    public Projectile(double x, double y, double speed, int damage, double direction, Fighter owner) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.damage = damage;
        this.direction = direction;
        this.owner = owner;

        shape = new Circle(10, Color.BLACK);
        shape.setCenterX(x);
        shape.setCenterY(y);
    }

    public void update() {
        x += speed * direction;
        shape.setCenterX(x);
    }

    public Circle getShape() { return shape; }
    public Fighter getOwner() { return owner; }
    public int getDamage() { return damage; }
    public double getX() { return x; }
}
