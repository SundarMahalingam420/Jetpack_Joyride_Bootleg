package com.game.V2;

import com.badlogic.gdx.graphics.Texture;

import java.util.Random;

public class MiniGameFunction {

    public static Random random = new Random();
    public static float spawningRegionX;
    public static float spawningRegionY;
    public static float spikeSpeed = 1f;

    public static Texture spikeTexture = new Texture("player/spike.png");

    public void spikeSpawner(int amount, float start_x, float start_y) {

        for(int i = 0; i<amount; i++) {
            Level.batch.begin();
            Level.batch.draw(spikeTexture, start_x,start_y);
            Level.batch.end();

            start_y = start_y + 16;

        }

    }

    public void flyingSpikeSpawner(){

        spawningRegionX = spawningRegionX + spikeSpeed;

        Level.batch.begin();
        Level.batch.draw(spikeTexture, spawningRegionX, spawningRegionY);
        Level.batch.end();

    }

}
