package com.spaceinvaders.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class InputManager {
    private boolean[] keys = new boolean[256];

    public void update() {
        for (int i = 0; i < 256; i++) {
            keys[i] = Gdx.input.isKeyPressed(i);
        }
    }

    public boolean isPressed(int key) {
        return keys[key];
    }
}
