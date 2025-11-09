package com.spaceinvaders.game.levels;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.spaceinvaders.game.entities.Enemy;
import com.spaceinvaders.game.GameEngine;
import java.util.ArrayList;
import java.util.List;

public class EnemyWave implements GameLevel {
    private List<Enemy> enemies = new ArrayList<>();

    public void addEnemy(double x, double y, String type) {
        enemies.add(new Enemy(x, y, type));
    }

    @Override
    public void update(GameEngine engine) {
        for (Enemy e : enemies)
            e.update();
    }

    @Override
    public void render(SpriteBatch batch, Texture tex) {
        for (Enemy e : enemies)
            e.render(batch, tex);
    }

    @Override
    public void add(GameLevel child) {
    }

    @Override
    public void remove(GameLevel child) {
    }
}
