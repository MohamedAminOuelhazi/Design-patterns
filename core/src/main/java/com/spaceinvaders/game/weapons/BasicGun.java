package com.spaceinvaders.game.weapons;

import com.spaceinvaders.game.entities.BasicProjectile;
import com.spaceinvaders.game.entities.Projectile;
import java.util.ArrayList;
import java.util.List;

public class BasicGun implements weapon {
    @Override
    public List<Projectile> shoot(double x, double y) {
        List<Projectile> list = new ArrayList<>();
        list.add(new BasicProjectile(x, y, 0, 500));
        return list;
    }
}
