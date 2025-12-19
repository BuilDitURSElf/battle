package com.example.battle;

import javafx.scene.paint.Color;

public class Mage extends Fighter {

    public Mage(double x, double y, Weapon weapon) {
        super(x, y, weapon, Color.PURPLE);
    }

    @Override
    public void moveUp()    { setY(getY() - 3); }
    @Override
    public void moveDown()  { setY(getY() + 3); }
    @Override
    public void moveLeft()  { setX(getX() - 3); setDirection(-1); }
    @Override
    public void moveRight() { setX(getX() + 3); setDirection(1); }
}
