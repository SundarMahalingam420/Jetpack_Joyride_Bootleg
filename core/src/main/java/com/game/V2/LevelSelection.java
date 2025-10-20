package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;

public class LevelSelection implements Screen {

    Main main;
    Physics phy;
    Spawner spawn;
    TileMap tilemap;

    Table table;

    Label label;
    Label LevelName;
    TextButton level1;
    public static TextButton level2;
    public static TextButton level3;
    public static TextButton miniGame;

    TextButton backButton;

    public LevelSelection(Main main) {
        this.main = main;
    }

    @Override
    public void show() {
        phy = new Physics();
        spawn = new Spawner();
        tilemap = new TileMap();

        table = new Table(MainMenu.skin);
        table.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f,MainMenu.stage.getViewport().getWorldHeight()/2f);

        label = new Label("SELECT LEVEL", MainMenu.skin);
        label.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f-50f,400f);
        MainMenu.stage.addActor(label);

        level1 = new TextButton(" 1 ", MainMenu.skin);
        level2 = new TextButton(" 2 ", MainMenu.skin);
        level3 = new TextButton(" 3 ", MainMenu.skin);
        miniGame = new TextButton(" X ", MainMenu.skin);

        backButton = new TextButton("BACK", MainMenu.skin);

        LevelName = new Label("",MainMenu.skin);
        LevelName.setPosition(10f,15f);
        MainMenu.stage.addActor(LevelName);

        table.add(level1);
        table.defaults().space(30f);
        table.add(level2);
        table.defaults().space(30f);
        table.add(level3);
        table.defaults().space(30f);
        table.add(miniGame);
        table.add(backButton);

        MainMenu.stage.addActor(table);

    }

    @Override
    public void render(float v) {
        Main.FPS = Gdx.graphics.getFramesPerSecond();
        Main.showFPS.setText("FPS: "+ Main.FPS);

        ScreenUtils.clear(0f, 0f, 0f, 1f);

        MainMenu.stage.act(Gdx.graphics.getDeltaTime());
        MainMenu.stage.draw();

        if(level1.isPressed()) {
            Main.LEVEL_ID = 1;
            AudioSystem.backgroundMusic.stop();
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            TileMap.loader = new TmxMapLoader();
            TileMap.map = TileMap.loader.load("maps/Tilemaps/level_1.tmx");
            TileMap.map_renderer = new OrthogonalTiledMapRenderer(TileMap.map);

            phy.Physics_Sim();
            spawn.Spawning_System();
            tilemap.Maps();

            AudioSystem.buttonSound.play();
            Player.booster_level = 100f;
            Player.jump_speed = 2000f;

            main.setScreen(new Level(main));
        }

        if(level2.isPressed()) {
            Main.LEVEL_ID = 2;
            AudioSystem.backgroundMusic.stop();
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            TileMap.loader = new TmxMapLoader();
            TileMap.map = TileMap.loader.load("maps/Tilemaps/level_2.tmx");
            TileMap.map_renderer = new OrthogonalTiledMapRenderer(TileMap.map);

            phy.Physics_Sim();
            spawn.Spawning_System();
            tilemap.Maps();

            Physics.Player_body.setTransform(185,200,0);
            AudioSystem.buttonSound.play();
            AudioSystem.teleportSound.play();
            Player.booster_level = 100f;
            Player.jump_speed = 2000f;

            main.setScreen(new Level(main));
        }

        if(level3.isPressed()) {
            Main.LEVEL_ID = 3;
            AudioSystem.backgroundMusic.stop();
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            TileMap.loader = new TmxMapLoader();
            TileMap.map = TileMap.loader.load("maps/Tilemaps/level_3.tmx");
            TileMap.map_renderer = new OrthogonalTiledMapRenderer(TileMap.map);

            phy.Physics_Sim();
            spawn.Spawning_System();
            tilemap.Maps();

            Physics.Player_body.setTransform(185,120,0);
            AudioSystem.buttonSound.play();
            AudioSystem.teleportSound.play();
            Player.booster_level = 100f;
            Player.jump_speed = 2000f;

            main.setScreen(new Level(main));
        }

        if(miniGame.isPressed()) {
            Main.LEVEL_ID = 4;
            AudioSystem.backgroundMusic.stop();
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            TileMap.loader = new TmxMapLoader();
            TileMap.map = TileMap.loader.load("maps/Tilemaps/mini_game.tmx");
            TileMap.map_renderer = new OrthogonalTiledMapRenderer(TileMap.map);

            phy.Physics_Sim();
            spawn.Spawning_System();
            tilemap.Maps();

            Physics.Player_body.setTransform(TileMap.water.getWidth()*TileMap.water.getTileWidth()/2f,120,0);
            AudioSystem.buttonSound.play();
            Player.speed = 0f;
            Player.booster_level = 100f;
            Player.jump_speed = 2000f;

            main.setScreen(new Level(main));
        }

        if(backButton.isPressed()) {
            MainMenu.stage.clear();
            MainMenu.stage.addActor(Main.showFPS);

            AudioSystem.buttonSound.play();

            main.setScreen(new MainMenu(main));
        }

        //Visual Effects(Button)
        if(level1.isOver()) {
            level1.setColor(Color.LIGHT_GRAY);
            LevelName.setText("The Beginning");
        }
        else if(level2.isOver()) {
            level2.setColor(Color.LIGHT_GRAY);
            LevelName.setText("Ouch!");
        }
        else if(level3.isOver()) {
            level3.setColor(Color.LIGHT_GRAY);
            LevelName.setText("I Hate Spikes!!!");
        }
        else if(miniGame.isOver()) {
            miniGame.setColor(Color.LIGHT_GRAY);
            LevelName.setText("Mini Game (Under Development)");
        }
        else if(backButton.isOver()) {
            backButton.setColor(Color.LIGHT_GRAY);
        }
        else{
            level1.setColor(Color.GRAY);
            level2.setColor(Color.GRAY);
            level3.setColor(Color.GRAY);
            miniGame.setColor(Color.GRAY);
            backButton.setColor(Color.GRAY);
        }
        if(!level1.isOver() && !level2.isOver() && !level3.isOver() && !miniGame.isOver() && !backButton.isOver()) {
            LevelName.setText("");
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
