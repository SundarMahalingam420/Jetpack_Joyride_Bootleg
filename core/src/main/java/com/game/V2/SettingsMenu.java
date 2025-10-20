package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.Objects;

public class SettingsMenu implements Screen {

    Main main;

    Label label;
    Table table;

    CheckBox musicCheckBox;
    CheckBox audioCheckBox;

    SelectBox<String> windowSizeSettings;

    TextButton backButton;

    public SettingsMenu(Main main) {
        this.main = main;
    }

    @Override
    public void show() {

        Gdx.input.setInputProcessor(MainMenu.stage);

        label = new Label("Settings", MainMenu.skin);
        label.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f-30f,400f);
        MainMenu.stage.addActor(label);

        table = new Table();
        table.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f,MainMenu.stage.getViewport().getWorldHeight()/2f);

        musicCheckBox = new CheckBox("MUSIC", MainMenu.skin);

        audioCheckBox = new CheckBox("AUDIO", MainMenu.skin);
        audioCheckBox.setChecked(true);

        windowSizeSettings = new SelectBox<>(MainMenu.skin);
        windowSizeSettings.setItems("640x480","1200x700","1920x1080");

        backButton = new TextButton("BACK", MainMenu.skin);
        backButton.setPosition(10f,10f);

        //adding widgets to the table
        table.add(musicCheckBox);
        table.row();
        table.add(audioCheckBox);
        table.row().space(10f);
        table.add(windowSizeSettings);
        table.row().space(10f);
        table.add(backButton);

        MainMenu.stage.addActor(table);

        if(Main.MUSIC_VARIABLE) {
            musicCheckBox.setChecked(false);
        }
        if(!Main.MUSIC_VARIABLE) {
            musicCheckBox.setChecked(true);
        }
    }
    @Override
    public void render(float v) {

        Main.FPS = Gdx.graphics.getFramesPerSecond();
        Main.showFPS.setText("FPS: "+ Main.FPS);

        ScreenUtils.clear(0f, 0f, 0f, 1f);

        MainMenu.stage.act(Gdx.graphics.getDeltaTime());
        MainMenu.stage.draw();

        //Music Controller
        if(!musicCheckBox.isChecked()) {
            AudioSystem.backgroundMusic.stop();
            Main.MUSIC_VARIABLE = true;

        }
        if(musicCheckBox.isChecked() && !AudioSystem.backgroundMusic.isPlaying()) {
            AudioSystem.backgroundMusic.play();
            Main.MUSIC_VARIABLE = false;
        }

        //Changes the Windows Size
        if(Objects.equals(windowSizeSettings.getSelected(), "640x480")) {
            Gdx.graphics.setWindowedMode(640,480);
        }

        else if(Objects.equals(windowSizeSettings.getSelected(), "1200x700")) {
            Gdx.graphics.setWindowedMode(1200,700);
        }
        else if(Objects.equals(windowSizeSettings.getSelected(), "1920x1080")) {
            Gdx.graphics.setWindowedMode(1920,1080);
        }

        //Back Button
        if(backButton.isPressed() && backButton.isOver()) {
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            AudioSystem.buttonSound.play();

            main.setScreen(new MainMenu(main));
        }

        //Visual Effects(Button)
        if(backButton.isOver()){
            backButton.setColor(Color.LIGHT_GRAY);
        }
        else{
            backButton.setColor(Color.GRAY);
        }

    }

    @Override
    public void resize(int i, int i1) {
        MainMenu.stage.getViewport().update(i,i1);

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
    }

}
