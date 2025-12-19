package com.example.battle;

import javafx.scene.paint.Color;

public class Archer extends Fighter {

    public Archer(double x, double y, Weapon weapon) {
        super(x, y, weapon, Color.GREEN);
    }

    @Override
    public void moveUp()    { setY(getY() - 6); }
    @Override
    public void moveDown()  { setY(getY() + 6); }
    @Override
    public void moveLeft()  { setX(getX() - 6); setDirection(-1); }
    @Override
    public void moveRight() { setX(getX() + 6); setDirection(1); }
}
