package com.spaceinvaders.game.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;

public class Enemy extends Entity {
    private String type;
    private int damage;
    private int shootTimer;

    public Enemy(double x, double y, String type) {
        super(x, y, 40, 40);
        this.type = type;
        this.damage = 10;
        this.shootTimer = 0;
        com.spaceinvaders.util.GameLog.entityCreated("Enemy", String.format("type=%s x=%.1f y=%.1f", type, x, y));
    }

    private double moveSpeed = 50.0; // pixels per second
    private boolean alive = true;

    public void update(float delta) {
        shootTimer++;
        y -= moveSpeed * delta; // Move down
    }

    public void render(SpriteBatch batch, Texture tex) {
        if (alive) {
            batch.draw(tex, (float) x, (float) y, (float) width, (float) height);
        }
    }

    public boolean isAlive() {
        return alive;
    }

    public String getType() {
        return type;
    }

    public void die() {
        if (alive) {
            alive = false;
            com.spaceinvaders.util.GameLog.entityDestroyed("Enemy", String.format("type=%s x=%.1f y=%.1f", type, x, y));
        }
    }
}
