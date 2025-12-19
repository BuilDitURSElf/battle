package com.example.battle;

public abstract class Weapon {

    private final String name;
    private final int damage;
    private final double speed;
    private final long cooldown;

    private long lastShotTime;

    private int ammo = 10;

    long reloadStart;     
    boolean reloading = false; 

    public Weapon(String name, int damage, double speed, long cooldown) {
        this.name = name;
        this.damage = damage;
        this.speed = speed;
        this.cooldown = cooldown;
    }

    public boolean isReloading() { return reloading; }
    public int getAmmo() { return ammo; }
    public double getSpeed() { return speed; }
    public int getDamage() { return damage; }

    public void reduceAmmo() {
        ammo--;
        if (ammo == 0) {
            reloading = true;
            reloadStart = System.currentTimeMillis();
        }
    }

    public void reload() {
        ammo = 10;
    }

    public boolean canShoot() {
        if (reloading) return false;

        long now = System.currentTimeMillis();
        if (now - lastShotTime >= cooldown) {
            lastShotTime = now;
            return true;
        }
        return false;
    }

    public abstract Projectile createProjectile(double startX, double startY, double direction, Fighter owner);
}