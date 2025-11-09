package com.spaceinvaders.states;

import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.input.InputManager;

public interface GameState {
    void update(GameEngine engine);
    void render(com.badlogic.gdx.graphics.g2d.SpriteBatch batch);
    void handleInput(InputManager input);
}
