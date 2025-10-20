
package com.game.V2;

import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer.Cell;

public class Spawner{

    TileMap tile = new TileMap();
    Fixture fixture_3;

    public void Spawning_System() {

        tile.Maps();

        //Generates Bodies For the Tilemaps (Can be Reused)
        //Ground
        for(int row = 0; row < TileMap.ground_layer.getHeight(); row++) {

            for(int col = 0; col < TileMap.ground_layer.getWidth(); col++) {

                Cell cell = TileMap.ground_layer.getCell(col,row);

                if(cell == null) continue;
                if(cell.getTile() == null) continue;

                Physics.bodyDef_static.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                Physics.Platform_body = Physics.world.createBody(Physics.bodyDef_static);
                fixture_3 = Physics.Platform_body.createFixture(Physics.fixtureDef_2);

            }

        }

        //Sky_Ground
        for(int row = 0; row < TileMap.sky_ground_layer.getHeight(); row++) {

            for(int col = 0; col < TileMap.sky_ground_layer.getWidth(); col++) {

                Cell cell = TileMap.sky_ground_layer.getCell(col,row);

                if(cell == null) continue;
                if(cell.getTile() == null) continue;

                Physics.bodyDef_static.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                Physics.Platform_body = Physics.world.createBody(Physics.bodyDef_static);
                fixture_3 = Physics.Platform_body.createFixture(Physics.fixtureDef_2);

            }

        }
        //Barrier
        for(int row = 0; row < TileMap.barrier.getHeight(); row++) {

            for(int col = 0; col < TileMap.barrier.getWidth(); col++) {

                Cell cell = TileMap.barrier.getCell(col,row);

                if(cell == null) continue;
                if(cell.getTile() == null) continue;

                Physics.bodyDef_static.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                Physics.Platform_body = Physics.world.createBody(Physics.bodyDef_static);
                fixture_3 = Physics.Platform_body.createFixture(Physics.fixtureDef_2);

            }

        }
        //Sign
        for(int row = 0; row < TileMap.sign.getHeight(); row++) {

            for(int col = 0; col < TileMap.sign.getWidth(); col++) {

                Cell cell = TileMap.sign.getCell(col,row);

                if(cell == null) continue;
                if(cell.getTile() == null) continue;

                Physics.sign_wireframe.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                Physics.Sign_body = Physics.world.createBody(Physics.sign_wireframe);
                fixture_3 = Physics.Sign_body.createFixture(Physics.sign_fixtureDef);

            }

        }
        //Portal
        for(int row = 0; row < TileMap.portal.getHeight(); row++) {

            for(int col = 0; col < TileMap.portal.getWidth(); col++) {

                Cell cell = TileMap.portal.getCell(col,row);

                if(cell == null) continue;
                if(cell.getTile() == null) continue;

                Physics.portal_wireframe.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                Physics.Portal_body = Physics.world.createBody(Physics.portal_wireframe);
                fixture_3 = Physics.Portal_body.createFixture(Physics.portal_fixtureDef);

            }

        }

        //Water
        for(int row = 0; row < TileMap.water.getHeight(); row++) {

            for(int col = 0; col < TileMap.water.getWidth(); col++) {

                Cell cell = TileMap.water.getCell(col,row);

                if(cell == null) continue;
                if(cell.getTile() == null) continue;

                Physics.water_wireframe.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                Physics.Water_body = Physics.world.createBody(Physics.water_wireframe);
                fixture_3 = Physics.Water_body.createFixture(Physics.water_fixtureDef);

            }

        }

        //Spike
        try{
            for(int row = 0; row < TileMap.spike.getHeight(); row++) {

                for(int col = 0; col < TileMap.spike.getWidth(); col++) {

                    Cell cell = TileMap.spike.getCell(col,row);

                    if(cell == null) continue;
                    if(cell.getTile() == null) continue;

                    if(cell.getFlipVertically() && cell.getTile() != null) {
                        Physics.spike_wireframe.angle = 3.15f;
                    }

                    Physics.spike_wireframe.position.set((col + 0.5f) * 16, (row + 0.5f) * 16);
                    Physics.Spike_body = Physics.world.createBody(Physics.spike_wireframe);
                    fixture_3 = Physics.Spike_body.createFixture(Physics.spike_fixtureDef);

                }

            }
        }
        catch(NullPointerException e) {
            System.out.println("No Spike Found.......continue");
        }




    }

}
