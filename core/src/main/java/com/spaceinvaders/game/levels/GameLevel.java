package com.spaceinvaders.game.levels;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.game.entities.Enemy;
import java.util.List;

public interface GameLevel {
    void update(GameEngine engine);

    void render(SpriteBatch batch, Texture enemyTex);

    void add(GameLevel child);

    void remove(GameLevel child);

    List<Enemy> getEnemies();
}
