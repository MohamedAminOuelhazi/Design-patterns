// core/src/main/java/com/spaceinvaders/screens/MenuScreen.java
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
import com.spaceinvaders.states.PlayingState;

public class MenuScreen extends AbstractScreen {
    private Texture btnUpTex;
    private Texture btnDownTex;
    private BitmapFont font;

    public MenuScreen(SpaceInvadersGame game, GameEngine engine) {
        super(game, engine);

        // create a minimal white-on-black UI without skin or external images
        font = new BitmapFont();

        Pixmap pUp = new Pixmap(1, 1, Format.RGBA8888);
        pUp.setColor(0f, 0f, 0f, 1f); // black
        pUp.fill();
        btnUpTex = new Texture(pUp);
        pUp.dispose();

        Pixmap pDown = new Pixmap(1, 1, Format.RGBA8888);
        pDown.setColor(0.15f, 0.15f, 0.15f, 1f); // slightly lighter for pressed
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

        // Title
        Label title = new Label("SPACE INVADERS", new Label.LabelStyle(font, com.badlogic.gdx.graphics.Color.WHITE));
        title.setFontScale(2.5f);

        TextButton play = new TextButton("JOUER", btnStyle);
        TextButton quit = new TextButton("QUITTER", btnStyle);

        play.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                engine.changeState(new PlayingState(engine));
                game.setScreen(new GameScreen(game, engine));
            }
        });

        quit.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent e, float x, float y) {
                Gdx.app.exit();
            }
        });

        table.add(title).padBottom(80).row();
        table.add(play).width(300).height(80).padBottom(30).row();
        table.add(quit).width(300).height(80);
    }

    @Override
    public void show() {
        // nothing special to do; input processor already set in AbstractScreen
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stage.act(delta);
        stage.draw();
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