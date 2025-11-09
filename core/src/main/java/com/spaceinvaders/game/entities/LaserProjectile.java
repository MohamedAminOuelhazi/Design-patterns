package com.spaceinvaders.game.entities;

public class LaserProjectile extends Projectile {
    public LaserProjectile(double x, double y, double vx, double vy) {
        super(x, y, vx, vy, 25, "player");
        com.spaceinvaders.util.GameLog.entityCreated("Projectile", String.format("Laser x=%.1f y=%.1f vx=%.1f vy=%.1f", x, y, vx, vy));
    }
}
