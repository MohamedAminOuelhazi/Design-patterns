package com.spaceinvaders.game.weapons;

import com.spaceinvaders.game.entities.LaserProjectile;
import com.spaceinvaders.game.entities.Projectile;
import java.util.ArrayList;
import java.util.List;

public class LaserGun extends WeaponDecorator {
    public LaserGun(weapon decorated) {
        super(decorated);
    }

    @Override
    public List<Projectile> shoot(double x, double y) {
        List<Projectile> shots = new ArrayList<>();
        for (Projectile p : decorated.shoot(x, y)) {
            shots.add(new LaserProjectile(p.getX(), p.getY(), p.getVx(), p.getVy()));
        }
        return shots;
    }
}
