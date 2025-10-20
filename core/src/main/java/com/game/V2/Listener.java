package com.game.V2;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.physics.box2d.*;

public class Listener implements ContactListener {

    Main main;
    Level level = new Level(main);

    int categoryBitsA;
    int categoryBitsB;

    private boolean shouldIgnoreContact(Contact contact) {
        // Example: Ignore contacts with bodies having categoryBits 0x0002
        categoryBitsA = contact.getFixtureA().getFilterData().categoryBits;
        categoryBitsB = contact.getFixtureB().getFilterData().categoryBits;

        // If the categoryBits match 0x0002, you can ignore that body in the contact listener
        return (categoryBitsA == 0x0002 || categoryBitsB == 0x0002);
    }

    @Override
    public void beginContact(Contact contact) {

        if(shouldIgnoreContact(contact)) {
            return;
        }
        if(categoryBitsA == 0x0003 || categoryBitsB == 0x0003) {
            Level.commonLabel.setText("Controls\nWSAD or Arrow Keys to move\nSpace to use the booster\n\n" +
                "Rules\nOn the bottom right of the screen, you can\n see the amount of fuel that is available," +
                "\nif you ran out of fuel the the game will end.\nSo make sure that you have enough fuel left.");
        }
        if(categoryBitsA == 0x0004 || categoryBitsB == 0x0004) {
            Player.speed = 0f;
            Player.jump_speed = 0f;
            Level.booster.setText("");
            AudioSystem.levelWinSound.play();
            AudioSystem.jetpackSound.stop();

            Level.levelCompleteText.setText("LEVEL COMPLETED");
            MainMenu.stage.addActor(Level.levelCompleteContainer);
            Level.booster.remove();
        }
        if(categoryBitsA == 0x0005 || categoryBitsB == 0x0005) {
            Player.speed = 0f;
            Player.jump_speed = 0f;
            Level.booster.setText("");
            AudioSystem.jetpackSound.stop();

            Level.levelCompleteText.setText("GAME OVER!");
            MainMenu.stage.addActor(Level.levelCompleteContainer);
            Level.booster.remove();
        }

        if(categoryBitsA == 0x0006 || categoryBitsB == 0x0006) {
            Player.speed = 0f;
            Player.jump_speed = 0f;
            Level.booster.setText("");
            AudioSystem.jetpackSound.stop();

            Level.levelCompleteText.setText("GAME OVER!");
            MainMenu.stage.addActor(Level.levelCompleteContainer);
            Level.booster.remove();
        }
    }

    @Override
    public void endContact(Contact contact) {
        if(shouldIgnoreContact(contact)) {
            return;
        }
        Level.commonLabel.setText("");
    }

    @Override
    public void preSolve(Contact contact, Manifold manifold) {

    }

    @Override
    public void postSolve(Contact contact, ContactImpulse contactImpulse) {

    }
}
