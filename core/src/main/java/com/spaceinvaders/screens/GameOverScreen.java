package com.spaceinvaders.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Pixmap.Format;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.spaceinvaders.SpaceInvadersGame;
import com.spaceinvaders.game.GameEngine;

public class GameOverScreen extends AbstractScreen {
    private Texture btnUpTex;
    private Texture btnDownTex;
    private BitmapFont font;

    public GameOverScreen(SpaceInvadersGame game, GameEngine engine) {
        super(game, engine);

        font = new BitmapFont();

        Pixmap pUp = new Pixmap(1, 1, Format.RGBA8888);
        pUp.setColor(0f, 0f, 0f, 1f);
        pUp.fill();
        btnUpTex = new Texture(pUp);
        pUp.dispose();

        Pixmap pDown = new Pixmap(1, 1, Format.RGBA8888);
        pDown.setColor(0.15f, 0.15f, 0.15f, 1f);
        pDown.fill();
        btnDownTex = new Texture(pDown);
        pDown.dispose();

        TextureRegionDrawable up = new TextureRegionDrawable(new TextureRegion(btnUpTex));
        TextureRegionDrawable down = new TextureRegionDrawable(new TextureRegion(btnDownTex));

        TextButton.TextButtonStyle btnStyle = new TextButton.TextButtonStyle();
        btnStyle.up = up;
        btnStyle.down = down;
        btnStyle.font = font;
        btnStyle.fontColor = com.badlogic.gdx.graphics.Color.WHITE;

        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        Label pause = new Label("PAUSE", new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.WHITE));
        pause.setFontScale(2.5f);

        TextButton retry = new TextButton("REESSAYER", btnStyle);
        TextButton menu = new TextButton("MENU", btnStyle);

        Label over = new Label("GAME OVER", new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.WHITE));

        retry.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                engine.changeState(new com.spaceinvaders.states.PlayingState(engine));
                game.setScreen(new GameScreen(game, engine));
            }
        });

        menu.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                engine.changeState(new com.spaceinvaders.states.MenuState(engine));
                game.setScreen(new MenuScreen(game, engine));
            }
        });

        table.add(over).padBottom(50).row();
        table.add(retry).width(250).height(70).padBottom(20).row();
        table.add(menu).width(250).height(70);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.5f, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void show() {
    }

    @Override
    public void dispose() {
        super.dispose();
        if (font != null)
            font.dispose();
        if (btnUpTex != null)
            btnUpTex.dispose();
        if (btnDownTex != null)
            btnDownTex.dispose();
    }
}
