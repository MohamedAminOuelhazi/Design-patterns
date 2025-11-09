package com.spaceinvaders.game.factory;

import com.spaceinvaders.game.entities.Projectile;

public abstract class ProjectileFactory {
    public abstract Projectile createProjectile(String type, double x, double y);
}
