package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;


public class MainMenu implements Screen {

    Main main;

    public static Stage stage;
    public static Skin skin;

    Texture backgroundImageTexture;
    public static Image backgroundImage;

    Label gameName;
    Label gameVersion;
    TextButton playButton;
    TextButton settingsButton;
    TextButton creditButton;

    public MainMenu(final Main main) {
        this.main = main;
    }

    @Override
    public void show() {

        stage = new Stage(new FitViewport(640, 480));
        Gdx.input.setInputProcessor(stage);
        skin = new Skin(Gdx.files.internal("scene 2d/uiskin.json"));

        Main.showFPS = new Label("", skin);
        Main.showFPS.setPosition(10f,460f);
        Main.showFPS.setVisible(true);
        stage.addActor(Main.showFPS);

        backgroundImageTexture = new Texture("Other/mainMenuBackground.png");
        backgroundImage = new Image(backgroundImageTexture);
        stage.addActor(backgroundImage);

        gameName = new Label("Game", skin);
        gameName.setPosition(stage.getViewport().getWorldWidth()/2f,400f);
        stage.addActor(gameName);

        gameVersion = new Label("Ver: 0.0.1",skin);
        gameVersion.setPosition(550,10);
        stage.addActor(gameVersion);

        playButton = new TextButton("PLAY", skin);
        playButton.setPosition(10f,200f);
        stage.addActor(playButton);

        settingsButton = new TextButton("SETTINGS", skin);
        settingsButton.setPosition(10f, 150f);
        stage.addActor(settingsButton);

        creditButton = new TextButton("CREDIT", skin);
        creditButton.setPosition(10f,100f);
        stage.addActor(creditButton);

    }

    @Override
    public void render(float v) {

        Main.FPS = Gdx.graphics.getFramesPerSecond();
        Main.showFPS.setText("FPS: "+ Main.FPS);

        ScreenUtils.clear(0f, 0f, 0f, 1f);

        stage.act(Gdx.graphics.getDeltaTime());
        stage.draw();

        if(playButton.isPressed()) {
            stage.clear();
            stage.addActor(Main.showFPS);
            MainMenu.stage.addActor(MainMenu.backgroundImage);
            AudioSystem.buttonSound.play();
            main.setScreen(new LevelSelection(main));
        }

        if(settingsButton.isPressed()) {
            stage.clear();
            stage.addActor(Main.showFPS);
            MainMenu.stage.addActor(MainMenu.backgroundImage);
            AudioSystem.buttonSound.play();
            main.setScreen(new SettingsMenu(main));
        }

        if(creditButton.isPressed()) {
            stage.clear();
            stage.addActor(Main.showFPS);
            MainMenu.stage.addActor(MainMenu.backgroundImage);
            AudioSystem.buttonSound.play();
            main.setScreen(new CreditScreen(main));
        }

        //Visual Effects (Button)
        //_______________________________________playButton--------------------------------------------//
        if(playButton.isOver()){
            playButton.setColor(Color.LIGHT_GRAY);
        }
        else{
            playButton.setColor(Color.GRAY);
        }

        //_______________________________________settingsButton_______________________________________//
        if(settingsButton.isOver()){
            settingsButton.setColor(Color.LIGHT_GRAY);
        }
        else{
            settingsButton.setColor(Color.GRAY);
        }

        //_______________________________________creditButton________________________________________//
        if(creditButton.isOver()){
            creditButton.setColor(Color.LIGHT_GRAY);
        }
        else{
            creditButton.setColor(Color.GRAY);
        }
    }

    @Override
    public void resize(int i, int i1) {
        stage.getViewport().update(i,i1);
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
