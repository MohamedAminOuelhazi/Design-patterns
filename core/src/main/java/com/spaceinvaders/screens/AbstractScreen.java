package com.spaceinvaders.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.spaceinvaders.SpaceInvadersGame;
import com.spaceinvaders.game.GameEngine;

public abstract class AbstractScreen implements Screen {
    protected SpaceInvadersGame game;
    protected GameEngine engine;
    protected Stage stage;

    public AbstractScreen(SpaceInvadersGame game, GameEngine engine) {
        this.game = game;
        this.engine = engine;
        this.stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void resize(int w, int h) {
        stage.getViewport().update(w, h, true);
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}
