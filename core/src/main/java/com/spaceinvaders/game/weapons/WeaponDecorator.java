package com.spaceinvaders.game.weapons;

import com.spaceinvaders.game.entities.Projectile;
import java.util.List;

public abstract class WeaponDecorator implements weapon {
    protected weapon decorated;

    public WeaponDecorator(weapon decorated) {
        this.decorated = decorated;
    }

    @Override
    public List<Projectile> shoot(double x, double y) {
        return decorated.shoot(x, y);
    }
}
