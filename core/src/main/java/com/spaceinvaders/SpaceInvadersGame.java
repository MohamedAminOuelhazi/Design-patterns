package com.spaceinvaders;

import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.screens.MenuScreen;

import com.badlogic.gdx.Game;

public class SpaceInvadersGame extends Game {
    private GameEngine engine;

    @Override
    public void create() {
        // Initialize logging first
        com.spaceinvaders.util.GameLog.init();
        com.spaceinvaders.util.GameLog.event("Game started");

        engine = new GameEngine(this);
        setScreen(new MenuScreen(this, engine));
    }

    public GameEngine getEngine() {
        return engine;
    }
}
