package com.spaceinvaders.game;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.spaceinvaders.SpaceInvadersGame;
import com.spaceinvaders.game.entities.*;
import com.spaceinvaders.game.factory.ProjectileFactory;
import com.spaceinvaders.input.InputManager;
import com.spaceinvaders.game.levels.GameLevel;
import com.spaceinvaders.states.GameState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameEngine {
    private GameState currentState;
    private GameLevel currentLevel;
    private Player player;
    private List<Enemy> enemies;
    private List<Projectile> projectiles;
    private InputManager input;
    private ProjectileFactory projectileFactory;
    private SpaceInvadersGame game;

    public GameEngine(SpaceInvadersGame game) {
        this.game = game;
        this.player = new Player(400, 50);
        this.enemies = new ArrayList<>();
        this.projectiles = new ArrayList<>();
        this.input = new InputManager();
        this.currentState = null;
    }

    public void update(float delta) {
        input.update();
        if (currentState != null)
            currentState.update(this);
        if (currentLevel != null)
            currentLevel.update(this);
        player.update(delta, input, this);
        updateProjectiles(delta);
        checkCollisions();
    }

    public void render(SpriteBatch batch, Texture p, Texture e, Texture b, Texture l) {
        player.render(batch, p);
        if (currentLevel != null)
            currentLevel.render(batch, e);
        for (Projectile proj : projectiles) {
            proj.render(batch, proj.getDamage() > 10 ? l : b);
        }
    }

    private void updateProjectiles(float delta) {
        Iterator<Projectile> it = projectiles.iterator();
        while (it.hasNext()) {
            Projectile p = it.next();
            p.update(delta);
            if (p.getY() > 600 || p.getY() < 0)
                {
                    com.spaceinvaders.util.GameLog.entityDestroyed("Projectile", String.format("out_of_bounds owner=%s x=%.1f y=%.1f", p.getOwner(), p.getX(), p.getY()));
                    it.remove();
                }
        }
    }

    private void checkCollisions() {
        if (currentLevel == null)
            return;

        // Check projectile collisions with enemies
        Iterator<Projectile> projIt = projectiles.iterator();
        while (projIt.hasNext()) {
            Projectile proj = projIt.next();

            // Check collision with each enemy
            for (Enemy enemy : currentLevel.getEnemies()) {
                if (!enemy.isAlive())
                    continue;

                // Simple rectangle collision check
                if (proj.getX() < enemy.getX() + enemy.getWidth() &&
                        proj.getX() + proj.getWidth() > enemy.getX() &&
                        proj.getY() < enemy.getY() + enemy.getHeight() &&
                        proj.getY() + proj.getHeight() > enemy.getY()) {

                    com.spaceinvaders.util.GameLog.collision(String.format("Projectile(owner=%s) hit Enemy(type=%s) at x=%.1f y=%.1f", proj.getOwner(), enemy.getType(), enemy.getX(), enemy.getY()));
                    enemy.die();
                    com.spaceinvaders.util.GameLog.entityDestroyed("Projectile", String.format("hit target type=%s x=%.1f y=%.1f", enemy.getType(), proj.getX(), proj.getY()));
                    projIt.remove();
                    break;
                }
            }
        }

        // Check enemies reaching bottom or player
        for (Enemy enemy : currentLevel.getEnemies()) {
            if (!enemy.isAlive())
                continue;

            // Enemy reaches bottom
            if (enemy.getY() <= 0) {
                // Instant death and show Game Over
                player.kill();
                com.spaceinvaders.util.GameLog.stateChange("Game", "PLAYING", "GAME_OVER");
                com.spaceinvaders.util.GameLog.event("Game over - enemy reached bottom");
                game.setScreen(new com.spaceinvaders.screens.GameOverScreen(game, this));
                break;
            }

            // Enemy collides with player
            if (enemy.getX() < player.getX() + player.getWidth() &&
                    enemy.getX() + enemy.getWidth() > player.getX() &&
                    enemy.getY() < player.getY() + player.getHeight() &&
                    enemy.getY() + enemy.getHeight() > player.getY()) {

                // Instant death and show Game Over
                player.kill();
                com.spaceinvaders.util.GameLog.stateChange("Game", "PLAYING", "GAME_OVER");
                com.spaceinvaders.util.GameLog.event("Game over - enemy collided with player");
                game.setScreen(new com.spaceinvaders.screens.GameOverScreen(game, this));
                break;
            }
        }
    }

    // Getters & Setters
    public void changeState(GameState state) {
        String from = (currentState == null) ? "NONE" : currentState.getClass().getSimpleName().replace("State", "").toUpperCase();
        String to = (state == null) ? "NONE" : state.getClass().getSimpleName().replace("State", "").toUpperCase();
        com.spaceinvaders.util.GameLog.stateChange("Game", from, to);
        this.currentState = state;
    }

    public void startLevel(GameLevel level) {
        this.currentLevel = level;
    }

    public Player getPlayer() {
        return player;
    }

    public void setProjectileFactory(ProjectileFactory f) {
        this.projectileFactory = f;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public void addProjectile(Projectile p) {
        projectiles.add(p);
    }

    public ProjectileFactory getProjectileFactory() {
        return projectileFactory;
    }

    public InputManager getInput() {
        return input;
    }

    public SpaceInvadersGame getGame() {
        return game;
    }
}
