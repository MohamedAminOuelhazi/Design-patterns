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
    }

    public void update() {
        shootTimer++;
    }

    public void render(SpriteBatch batch, Texture tex) {
        batch.draw(tex, (float) x, (float) y, (float) width, (float) height);
    }

    public void die() {
        /* remove */ }
}
