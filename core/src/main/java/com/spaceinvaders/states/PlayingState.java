package com.spaceinvaders.states;

import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.input.InputManager;

public class PlayingState implements GameState {
    private GameEngine engine;

    public PlayingState(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    public void update(GameEngine engine) {
        // Délégué à GameEngine
    }

    @Override
    public void render(com.badlogic.gdx.graphics.g2d.SpriteBatch batch) {}

    @Override
    public void handleInput(InputManager input) {}
}
