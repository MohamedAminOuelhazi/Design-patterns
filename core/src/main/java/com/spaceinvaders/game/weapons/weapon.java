package com.spaceinvaders.game.weapons;

import com.spaceinvaders.game.entities.Projectile;
import java.util.List;

public interface weapon {
    List<Projectile> shoot(double x, double y);
}
