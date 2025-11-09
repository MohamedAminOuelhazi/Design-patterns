package com.spaceinvaders.states;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.input.InputManager;

public class MenuState implements GameState {
    private GameEngine engine;

    public MenuState(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    public void update(GameEngine engine) {
    }

    @Override
    public void render(SpriteBatch batch) {
    }

    @Override
    public void handleInput(InputManager input) {
    }
}
