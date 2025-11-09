package com.spaceinvaders.game.weapons;

import com.spaceinvaders.game.entities.Projectile;
import java.util.ArrayList;
import java.util.List;

public class DoubleGun extends WeaponDecorator {
    public DoubleGun(weapon decorated) {
        super(decorated);
    }

    @Override
    public List<Projectile> shoot(double x, double y) {
        List<Projectile> shots = new ArrayList<>(decorated.shoot(x - 10, y));
        shots.addAll(decorated.shoot(x + 10, y));
        return shots;
    }
}
