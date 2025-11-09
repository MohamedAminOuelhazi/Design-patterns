package com.spaceinvaders.game.levels;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.game.entities.Enemy;
import java.util.ArrayList;
import java.util.List;

public class Level implements GameLevel {
    private List<GameLevel> children = new ArrayList<>();

    @Override
    public void update(GameEngine engine) {
        for (GameLevel child : children)
            child.update(engine);
    }

    @Override
    public void render(SpriteBatch batch, Texture tex) {
        for (GameLevel child : children)
            child.render(batch, tex);
    }

    @Override
    public void add(GameLevel child) {
        children.add(child);
    }

    @Override
    public void remove(GameLevel child) {
        children.remove(child);
    }

    @Override
    public List<Enemy> getEnemies() {
        List<Enemy> allEnemies = new ArrayList<>();
        for (GameLevel child : children) {
            allEnemies.addAll(child.getEnemies());
        }
        return allEnemies;
    }
}
