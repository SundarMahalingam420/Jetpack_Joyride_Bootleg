package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class Player implements Screen {

    public static Sprite player;
    public static Texture player_texture;
    Texture image;

    public static float booster_level = 100f;
    public static final float booster_reduction = 0.02f;

    public static float speed = 750f;
    public static float jump_speed = 2000f;

    @Override
    public void show() {
        player_texture = new Texture("player/player.png");
        image = new Texture("player/Player_1.png");
        player = new Sprite(player_texture);
    }

    @Override
    public void render(float v) {

    }

    public void controller() {
        //Player_Controls
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.A)) {

            Physics.Player_body.applyForceToCenter(-speed,0f,true);
            player.setFlip(true, false);
        }

        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D)) {

            Physics.Player_body.applyForceToCenter(speed,0f,true);
            player.setFlip(false, false);

        }
        if(Gdx.input.isKeyPressed(Input.Keys.SPACE)) {

            if(booster_level <= 0) {
                booster_level = 0.02f;
            }

            player.setTexture(new Texture("player/player_jump.png"));

            Physics.Player_body.applyForceToCenter(0f,jump_speed,true);
            booster_level = booster_level - booster_reduction;
            Level.booster.setText(booster_level + "/100");

            AudioSystem.jetpackSound.play();

        }
        if(!Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
            AudioSystem.jetpackSound.stop();
            player.setTexture(new Texture("player/player.png"));
        }
    }

    @Override
    public void resize(int i, int i1) {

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
        player_texture.dispose();
        image.dispose();
    }
}
