package com.spaceinvaders.game.entities;

public class BasicProjectile extends Projectile {
    public BasicProjectile(double x, double y, double vx, double vy) {
        super(x, y, vx, vy, 10, "player");
        com.spaceinvaders.util.GameLog.entityCreated("Projectile", String.format("Basic x=%.1f y=%.1f vx=%.1f vy=%.1f", x, y, vx, vy));
    }
}
