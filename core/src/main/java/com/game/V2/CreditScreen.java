package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;

public class CreditScreen implements Screen {

    Main main;

    Label devName;
    Label specialThanks;
    Table tableCredit;

    TextButton backButtonCredit;

    public CreditScreen(Main main) {
        this.main = main;
    }

    @Override
    public void show() {
        devName = new Label("Made By: Sundar Mahalingam", MainMenu.skin);
        specialThanks = new Label("Special Thanks To: Pixabay", MainMenu.skin);
        tableCredit = new Table(MainMenu.skin);
        tableCredit.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f,MainMenu.stage.getViewport().getWorldHeight()/2f);

        backButtonCredit = new TextButton("BACK", MainMenu.skin);

        tableCredit.add(devName);
        tableCredit.row();
        tableCredit.add(specialThanks);
        tableCredit.row();
        tableCredit.add(backButtonCredit);

        MainMenu.stage.addActor(tableCredit);

    }

    @Override
    public void render(float v) {
        Main.FPS = Gdx.graphics.getFramesPerSecond();
        Main.showFPS.setText("FPS: "+ Main.FPS);

        ScreenUtils.clear(0f, 0f, 0f, 1f);

        MainMenu.stage.act(Gdx.graphics.getDeltaTime());
        MainMenu.stage.draw();

        if(backButtonCredit.isPressed()) {
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            AudioSystem.buttonSound.play();

            main.setScreen(new MainMenu(main));
        }

        //Visual Effects(Button)
        if(backButtonCredit.isOver()) {
            backButtonCredit.setColor(Color.LIGHT_GRAY);
        }
        else{
            backButtonCredit.setColor(Color.GRAY);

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
