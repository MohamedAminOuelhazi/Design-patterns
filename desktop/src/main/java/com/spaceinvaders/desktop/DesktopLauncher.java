package com.spaceinvaders.desktop;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.spaceinvaders.SpaceInvadersGame; 

public class DesktopLauncher {
    public static void main(String[] arg) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("Space Invaders - Design Patterns 2025");
        config.setWindowedMode(800, 600);
        new Lwjgl3Application(new SpaceInvadersGame(), config);
    }
}
