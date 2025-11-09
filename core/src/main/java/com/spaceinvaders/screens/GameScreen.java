package com.spaceinvaders.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.spaceinvaders.SpaceInvadersGame;
import com.spaceinvaders.game.GameEngine;
import com.spaceinvaders.game.levels.EnemyWave;
import com.spaceinvaders.game.levels.Level;
import com.spaceinvaders.game.weapons.BasicGun;
import com.spaceinvaders.game.weapons.DoubleGun;
import com.spaceinvaders.game.weapons.LaserGun;

public class GameScreen extends AbstractScreen {
    private SpriteBatch batch;
    private Texture playerTex, enemyTex, bulletTex, laserTex;

    public GameScreen(SpaceInvadersGame game, GameEngine engine) {
        super(game, engine);
        batch = new SpriteBatch();

        playerTex = new Texture("player.png");
        enemyTex = new Texture("enemy.png");
        bulletTex = new Texture("bullet.png");
        laserTex = new Texture("laser.png");

        // Composite
        Level level = new Level();
        for (int i = 0; i < 3; i++) {
            EnemyWave wave = new EnemyWave();
            for (int j = 0; j < 10; j++) {
                wave.addEnemy(100 + j * 60, 500 - i * 80, "basic");
            }
            level.add(wave);
        }
        engine.startLevel(level);

        // Decorator
        var weapon = new LaserGun(new DoubleGun(new BasicGun()));
        engine.getPlayer().setWeapon(weapon);

        // Factory
        engine.setProjectileFactory(new com.spaceinvaders.game.factory.PlayerProjectileFactory());
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0.05f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        engine.update(delta);

        batch.begin();
        engine.render(batch, playerTex, enemyTex, bulletTex, laserTex);
        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            engine.changeState(new com.spaceinvaders.states.PauseState(engine));
            game.setScreen(new PauseScreen(game, engine));
        }
    }

    @Override
    public void dispose() {
        super.dispose();
        batch.dispose();
        playerTex.dispose();
        enemyTex.dispose();
        bulletTex.dispose();
        laserTex.dispose();
    }

    @Override
    public void show() {
    }
}
