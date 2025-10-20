package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

public class AudioSystem{

    public static Music backgroundMusic;
    public static Music natureMusic;

    public static Sound jetpackSound;
    public static Sound levelWinSound;
    public static Sound teleportSound;
    public static Sound buttonSound;

    public void createMusic() {
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal("Music & Audio/background.mp3"));
        backgroundMusic.setVolume(0.3f);
        backgroundMusic.setLooping(true);

        natureMusic = Gdx.audio.newMusic(Gdx.files.internal("Music & Audio/Sound Effects/Nature Sounds.wav"));
        natureMusic.setVolume(0.4f);
        natureMusic.setLooping(true);

        jetpackSound = Gdx.audio.newSound(Gdx.files.internal("Music & Audio/Sound Effects/Jetpack_sound.wav"));
        jetpackSound.setLooping(0,true);

        levelWinSound = Gdx.audio.newSound(Gdx.files.internal("Music & Audio/Sound Effects/Level Win.wav"));

        teleportSound = Gdx.audio.newSound(Gdx.files.internal("Music & Audio/Sound Effects/Portal_Sound.mp3"));

        buttonSound = Gdx.audio.newSound(Gdx.files.internal("Music & Audio/Sound Effects/Button_Sound.mp3"));

    }

}
