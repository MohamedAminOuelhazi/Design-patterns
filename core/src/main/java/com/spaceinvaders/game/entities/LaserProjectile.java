package com.spaceinvaders.game.entities;

public class LaserProjectile extends Projectile {
    public LaserProjectile(double x, double y, double vx, double vy) {
        super(x, y, vx, vy, 25, "player");
    }
}
