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
                it.remove();
        }
    }

    private void checkCollisions() {
        // À implémenter
    }

    // Getters & Setters
    public void changeState(GameState state) {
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
