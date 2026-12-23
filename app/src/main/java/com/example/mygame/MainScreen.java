package com.example.mygame;

import android.util.Log;

import com.badlogic.androidgames.framework.Color;
import com.badlogic.androidgames.framework.Game;
import com.badlogic.androidgames.framework.Graphics;
import com.badlogic.androidgames.framework.Input;
import com.badlogic.androidgames.framework.Pixmap;
import com.badlogic.androidgames.framework.Screen;

public class MainScreen extends Screen {

    private Pixmap warriorSprite;

    public MainScreen(Game game) {
        super(game);
        
        // Load an image from assets
        warriorSprite = game.getGraphics().newPixmap("warrior.png", Graphics.PixmapFormat.ARGB4444);
    }

    @Override
    public void update(float deltaTime) {
        Input input = game.getInput();

        if (input.isTouchDown(0)) {
            int x = input.getTouchX(0);
            int y = input.getTouchY(0);
            Log.d("MainScreen", "Touch position: " + x + ", " + y);
        }
    }

    @Override
    public void present(float deltaTime) {
        Graphics graphics = game.getGraphics();

        // Clear the screen before painting the next frame!
        graphics.clear(Color.BLACK);

        // Draw a red rectangle
        graphics.drawRect(100, 100, 50, 90, Color.RED);

        // Draw a sprite at the center of the screen
        int screenCenterX = graphics.getWidth() / 2;
        int screenCenterY = graphics.getHeight() / 2;
        int warriorX = screenCenterX - warriorSprite.getWidth() / 2;
        int warriorY = screenCenterY - warriorSprite.getHeight() / 2;
        graphics.drawPixmap(warriorSprite, warriorX, warriorY);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {
        // Remember to dispose the resources once finished!
        warriorSprite.dispose();
        warriorSprite = null;
    }

}
