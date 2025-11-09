package com.spaceinvaders.game.entities;

public class BasicProjectile extends Projectile {
    public BasicProjectile(double x, double y, double vx, double vy) {
        super(x, y, vx, vy, 10, "player");
    }
}
