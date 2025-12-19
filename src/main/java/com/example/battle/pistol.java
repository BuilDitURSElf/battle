package com.example.battle;
public class pistol extends Weapon {

    public pistol() {
        super("Pistol", 10, 6.0, 400);
    }

    @Override
    public Projectile createProjectile(double startX, double startY, double direction, Fighter owner) {
        Projectile p = new Projectile(startX, startY, getSpeed(), getDamage(), direction, owner);
        return p;
    }
}
