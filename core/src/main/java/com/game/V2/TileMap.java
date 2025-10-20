
package com.game.V2;

import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;

public class TileMap{

    public static TiledMap map;
    public static TmxMapLoader loader;
    public static OrthogonalTiledMapRenderer map_renderer;
    public static TiledMapTileLayer ground_layer;
    public static TiledMapTileLayer sky_ground_layer;
    public static TiledMapTileLayer barrier;
    public static TiledMapTileLayer sign;
    public static TiledMapTileLayer portal;
    public static TiledMapTileLayer water;
    public static TiledMapTileLayer spike;

    public void Maps() {

        loader = new TmxMapLoader();

        ground_layer = (TiledMapTileLayer) map.getLayers().get("Ground");
        sky_ground_layer = (TiledMapTileLayer) map.getLayers().get("Sky_Ground");
        barrier = (TiledMapTileLayer) map.getLayers().get("Barrier");
        sign = (TiledMapTileLayer) map.getLayers().get("Sign");
        portal = (TiledMapTileLayer) map.getLayers().get("Portal");
        water = (TiledMapTileLayer) map.getLayers().get("Water");
        spike = (TiledMapTileLayer) map.getLayers().get("Spike");

        barrier.setVisible(false);
    }

}
