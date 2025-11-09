package com.spaceinvaders.game.levels;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.Gdx;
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
        for (Enemy e : enemies) {
            e.update(Gdx.graphics.getDeltaTime());
        }
    }

    @Override
    public void render(SpriteBatch batch, Texture tex) {
        for (Enemy e : enemies) {
            if (e.isAlive()) {
                e.render(batch, tex);
            }
        }
    }

    @Override
    public void add(GameLevel child) {
        // Composite pattern not used for EnemyWave
    }

    @Override
    public void remove(GameLevel child) {
        // Composite pattern not used for EnemyWave
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
