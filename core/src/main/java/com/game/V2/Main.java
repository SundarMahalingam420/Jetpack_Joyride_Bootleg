package com.game.V2;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

public class Main extends Game {

    AudioSystem audioSystem = new AudioSystem();

    public static float FPS;
    public static Label showFPS;
    public static int LEVEL_ID;
    public static boolean MUSIC_VARIABLE = false;

    @Override
    public void create() {

        //LEVEL_ID
        /*
        1 -> level_1
        2 -> level_2
        3 -> level_3
        4 -> miniGame
        */

        audioSystem.createMusic();
        AudioSystem.backgroundMusic.play();

        //this.setScreen(new MainMenu(this));
        this.setScreen(new MainMenu(this));
    }

}
