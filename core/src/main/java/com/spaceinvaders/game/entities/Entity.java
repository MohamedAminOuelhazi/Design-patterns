package com.spaceinvaders.game.entities;

import com.badlogic.gdx.math.Rectangle;

public abstract class Entity {
    protected double x, y;
    protected double width, height;

    public Entity(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public Rectangle getBounds() {
        return new Rectangle((float) x, (float) y, (float) width, (float) height);
    }

    public boolean collidesWith(Entity other) {
        return getBounds().overlaps(other.getBounds());
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}
