package com.spaceinvaders.game.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.input.InputManager;
import com.spaceinvaders.game.weapons.weapon;
import java.util.List;

public class Player extends Entity {
    private int lives = 3;
    private double speed = 300;
    private weapon weapon;

    public Player(double x, double y) {
        super(x, y, 50, 50);
        this.weapon = null;
    }

    public void update(float delta, InputManager input, GameEngine engine) {
        if (input.isPressed(com.badlogic.gdx.Input.Keys.LEFT))
            x -= speed * delta;
        if (input.isPressed(com.badlogic.gdx.Input.Keys.RIGHT))
            x += speed * delta;
        if (input.isPressed(com.badlogic.gdx.Input.Keys.SPACE) && weapon != null) {
            List<Projectile> shots = weapon.shoot(x + 20, y + 40);
            for (Projectile p : shots) {
                engine.addProjectile(p);
            }
        }
        x = MathUtils.clamp((float) x, 0, 800 - width);
    }

    public void render(SpriteBatch batch, Texture tex) {
        batch.draw(tex, (float) x, (float) y, (float) width, (float) height);
    }

    public void setWeapon(weapon w) {
        this.weapon = w;
        if (w != null) {
            String name = w.getClass().getSimpleName();
            com.spaceinvaders.util.GameLog.decoratorApplied(name, "Player", null);
        } else {
            com.spaceinvaders.util.GameLog.decoratorRemoved("Weapon", "Player");
        }
    }

    public boolean isAlive() {
        return lives > 0;
    }

    public void die() {
        lives--;
    }

    /**
     * Instant kill the player (used when an enemy reaches the player).
     */
    public void kill() {
        lives = 0;
    }
}
