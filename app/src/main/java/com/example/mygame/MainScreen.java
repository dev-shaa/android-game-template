package com.example.mygame;

import com.badlogic.androidgames.framework.Color;
import com.badlogic.androidgames.framework.Game;
import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Input;
import com.badlogic.androidgames.framework.Screen;

public class MainScreen extends Screen {

    private int x, y;
    private int width = 50;
    private int height = 50;

    public MainScreen(Game game) {
        super(game);
    }

    @Override
    public void update(float deltaTime) {
        Input input = game.getInput();

        if (input.isTouchDown(0)) {
            x = input.getTouchX(0);
            y = input.getTouchY(0);
        }
    }

    @Override
    public void present(float deltaTime) {
        Graphics graphics = game.getGraphics();
        graphics.clear(Color.BLACK);
        graphics.drawRect(x - width / 2, y - width / 2, width, height, Color.RED);

        graphics.drawText("Hello, world!", 0, 50, 16, Color.WHITE);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {

    }

}
