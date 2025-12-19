package com.example.battle;

import javafx.scene.paint.Color;

public class Warrior extends Fighter {

    public Warrior(double x, double y, Weapon weapon) {
        super(x, y, weapon, Color.BLUE);
    }

    @Override
    public void moveUp()    { setY(getY() - 4); }
    @Override
    public void moveDown()  { setY(getY() + 4); }
    @Override
    public void moveLeft()  { setX(getX() - 4); setDirection(-1); }
    @Override
    public void moveRight() { setX(getX() + 4); setDirection(1); }
}
