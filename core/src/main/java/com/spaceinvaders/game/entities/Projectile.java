package com.spaceinvaders.game.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;

public abstract class Projectile extends Entity {
    protected double vx, vy;
    protected int damage;
    protected String owner;

    public Projectile(double x, double y, double vx, double vy, int damage, String owner) {
        super(x, y, 8, 16);
        this.vx = vx;
        this.vy = vy;
        this.damage = damage;
        this.owner = owner;
    }

    public void update(float delta) {
        x += vx * delta;
        y += vy * delta;
    }

    public void render(SpriteBatch batch, Texture tex) {
        batch.draw(tex, (float) x, (float) y, (float) width, (float) height);
    }

    public int getDamage() {
        return damage;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public String getOwner() {
        return owner;
    }
}
