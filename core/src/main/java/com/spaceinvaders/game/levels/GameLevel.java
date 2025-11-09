package com.spaceinvaders.game.levels;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.spaceinvaders.game.GameEngine;

public interface GameLevel {
    void update(GameEngine engine);

    void render(SpriteBatch batch, Texture enemyTex);

    void add(GameLevel child);

    void remove(GameLevel child);
}
