package com.game.V2;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.Timer;

public class Level implements Screen {

    Main main;

    public static Box2DDebugRenderer debugRenderer;
    public static SpriteBatch batch;
    public static OrthographicCamera camera;

    public static float player_x;
    public static float player_y;

    public static Label commonLabel;
    public static Label booster;

    public static Label levelCompleteText;
    Label levelPauseText;
    TextButton restartButton;
    TextButton mainMenuButton;
    TextButton resumeButton;
    Image levelCompleteBackgroundOverlay;
    public static Table levelCompleteContainer;
    Table levelPauseContainer;

    boolean paused = false;

    Player player = new Player();
    Physics phy = new Physics();
    Spawner spawn = new Spawner();
    MiniGameFunction miniGame = new MiniGameFunction();

    //MiniGame Variables
    float moveSpikeOnX = 0;

    public Level(final Main main) {
        this.main = main;
    }

    @Override
    public void show() {
        debugRenderer = new Box2DDebugRenderer();
        debugRenderer.setDrawBodies(false);

        player.show();
        Player.speed = 750f;
        Player.jump_speed = 2000f;
        Player.booster_level = 100f;

        batch = new SpriteBatch();

        float screen_Width = MainMenu.stage.getViewport().getWorldWidth();
        float screen_Height = MainMenu.stage.getViewport().getWorldHeight();
        camera = new OrthographicCamera(screen_Width,screen_Height);
        camera.position.set(player_x, 100f,0);
        camera.zoom = 0.45f;
        camera.update();

        MainMenu.stage.addActor(Main.showFPS);

        commonLabel = new Label("", MainMenu.skin);
        commonLabel.setPosition(10f,125f);
        MainMenu.stage.addActor(commonLabel);

        booster = new Label(Player.booster_level+"/100",MainMenu.skin);
        booster.setPosition(500f,20f);
        MainMenu.stage.addActor(booster);

        levelCompleteText = new Label("", MainMenu.skin);
        levelPauseText = new Label("GAME PAUSED", MainMenu.skin);
        restartButton = new TextButton("RESTART", MainMenu.skin);
        mainMenuButton = new TextButton("MAIN MENU", MainMenu.skin);
        resumeButton = new TextButton("RESUME", MainMenu.skin);
        levelCompleteBackgroundOverlay = new Image(new Texture("Other/Level_Complete_Overlay.png"));
        levelCompleteBackgroundOverlay.setSize(200,200);

        levelCompleteContainer = new Table(MainMenu.skin);
        levelCompleteContainer.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f,MainMenu.stage.getViewport().getWorldHeight()/2f);

        levelCompleteContainer.add(levelCompleteText);
        levelCompleteContainer.row().space(5f);
        levelCompleteContainer.add(restartButton);
        levelCompleteContainer.row().space(5f);
        levelCompleteContainer.add(mainMenuButton);

        AudioSystem.natureMusic.play();

        levelPauseContainer = new Table(MainMenu.skin);
        levelPauseContainer.setPosition(MainMenu.stage.getViewport().getWorldWidth()/2f,MainMenu.stage.getViewport().getWorldHeight()/2f);

        levelPauseContainer.add(levelPauseText);

        if(Main.LEVEL_ID == 1) {
            Physics.Player_body.setTransform(30,150,0);
        }

        if(Main.LEVEL_ID == 2) {
            Physics.Player_body.setTransform(185,200,0);
        }

        if(Main.LEVEL_ID == 3) {
            Physics.Player_body.setTransform(185,120,0);
        }

        if(Main.LEVEL_ID == 4) {
            Physics.Player_body.setTransform(TileMap.water.getWidth()*TileMap.water.getTileWidth()/2f,120,0);

            camera.zoom = 0.7f;
            Timer timer = new Timer();
            Timer.Task task = new Timer.Task() {
                @Override
                public void run() {
                    MiniGameFunction.spawningRegionY = MiniGameFunction.random.nextInt(300)+20;
                    MiniGameFunction.spawningRegionX = player_x - 200f;
                    MiniGameFunction.spikeSpeed = MiniGameFunction.spikeSpeed + 0.02f;

                }
            };
            timer.scheduleTask(task, 0, 5f);
        }

    }

    @Override
    public void render(float v) {

        moveSpikeOnX = moveSpikeOnX + 0.35f;

        if(!paused) {
            resume();
            levelPauseContainer.remove();
        }

        Main.FPS = Gdx.graphics.getFramesPerSecond();
        Main.showFPS.setText("FPS: "+ Main.FPS);

        ScreenUtils.clear(0f, 0f, 0f, 1f);

        player_x = Physics.Player_body.getPosition().x-8;
        player_y = Physics.Player_body.getPosition().y-8;

        player.controller();

        camera.position.set(player_x, 180f,0);
        camera.update();
        batch.setProjectionMatrix(camera.combined);

        TileMap.map_renderer.setView(camera);

        TileMap.map_renderer.render();

        batch.begin();
        batch.draw(Player.player,player_x,player_y);
        batch.end();

        if(Main.LEVEL_ID == 4) {
            miniGame.spikeSpawner(19, moveSpikeOnX, 15);
            miniGame.flyingSpikeSpawner();
            Player.booster_level = 100f;
        }

        debugRenderer.render(Physics.world, camera.combined);
        Physics.world.step(1/60f,6,2);

        MainMenu.stage.act(Gdx.graphics.getDeltaTime());
        MainMenu.stage.draw();

        if(Player.booster_level<=0) {
            Player.speed = 0f;
            Player.jump_speed = 0f;
            Level.booster.setText("");
            AudioSystem.jetpackSound.stop();

            Level.levelCompleteText.setText("GAME OVER!");
            MainMenu.stage.addActor(Level.levelCompleteContainer);
        }

        if(restartButton.isPressed()) {

            Physics.Player_body.setAwake(true);
            MainMenu.stage.clear();
            AudioSystem.natureMusic.play();
            main.setScreen(new Level(main));
        }

        if(mainMenuButton.isPressed()) {
            Main.LEVEL_ID = 0;
            AudioSystem.natureMusic.stop();
            AudioSystem.jetpackSound.stop();
            AudioSystem.buttonSound.play();
            AudioSystem.backgroundMusic.play();

            Physics.world.dispose();

            main.setScreen(new MainMenu(main));
        }

        if(Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
            paused = !paused;
            pause();
            levelCompleteText.setText("GAME PAUSED");
            MainMenu.stage.addActor(levelPauseContainer);

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    @Override
    public void resize(int i, int i1) {
        MainMenu.stage.getViewport().update(i,i1);
    }

    @Override
    public void pause() {
        Physics.Player_body.setActive(false);
        AudioSystem.natureMusic.pause();
    }

    @Override
    public void resume() {
        Physics.Player_body.setActive(true);
        AudioSystem.natureMusic.play();
    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        batch.dispose();
        phy.dispose_physics();
    }
}
