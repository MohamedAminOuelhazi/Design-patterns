package com.spaceinvaders.game.factory;

import com.spaceinvaders.game.entities.BasicProjectile;
import com.spaceinvaders.game.entities.LaserProjectile;
import com.spaceinvaders.game.entities.Projectile;

public class PlayerProjectileFactory extends ProjectileFactory {
    @Override
    public Projectile createProjectile(String type, double x, double y) {
        return switch (type) {
            case "laser" -> new LaserProjectile(x, y, 0, 600);
            default -> new BasicProjectile(x, y, 0, 500);
        };
    }
}
