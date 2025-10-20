
package com.game.V2;

import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.BodyDef.BodyType;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.math.Vector2;

public class Physics {

    public static World world;

    public static BodyDef bodyDef;
    public static BodyDef bodyDef_static;
    public static BodyDef sign_wireframe;
    public static BodyDef portal_wireframe;
    public static BodyDef water_wireframe;
    public static BodyDef spike_wireframe;

    public static Body Player_body;
    public static Body Platform_body;
    public static Body Sign_body;
    public static Body Portal_body;
    public static Body Water_body;
    public static Body Spike_body;

    PolygonShape shape;
    PolygonShape plat_shape;
    PolygonShape water_shape;
    PolygonShape spike_shape;

    public static FixtureDef fixtureDef;
    public static FixtureDef fixtureDef_2;
    public static FixtureDef sign_fixtureDef;
    public static FixtureDef portal_fixtureDef;
    public static FixtureDef water_fixtureDef;
    public static FixtureDef spike_fixtureDef;

    Fixture fixture;
    Fixture fixture_1;
    Fixture sign_fixture;
    Fixture portal_fixture;
    Fixture water_fixture;
    Fixture spike_fixture;

    public static Vector2[] vertices = new Vector2[3];

    public void Physics_Sim() {

        vertices[0] = new Vector2(-8f,-8f);
        vertices[1] = new Vector2(8f,-8f);
        vertices[2] = new Vector2(0f,6.9f);

        world = new World(new Vector2(0,-10f), true);
        world.setContactListener(new Listener());

        //Body Definition
        bodyDef = new BodyDef();
        bodyDef.type = BodyType.DynamicBody;
        bodyDef.position.set(30,150);

        bodyDef_static = new BodyDef();
        bodyDef_static.type = BodyType.StaticBody;

        sign_wireframe = new BodyDef();
        sign_wireframe.type = BodyType.KinematicBody;

        portal_wireframe = new BodyDef();
        portal_wireframe.type = BodyType.KinematicBody;

        water_wireframe = new BodyDef();
        water_wireframe.type = BodyType.KinematicBody;

        spike_wireframe = new BodyDef();
        spike_wireframe.type = BodyType.KinematicBody;

        //Bodies
        Player_body = world.createBody(bodyDef);
        Player_body.setUserData("Player");
        Player_body.setFixedRotation(true);
        Player_body.setLinearDamping(0.3f);
        Player_body.setGravityScale(1.4f);

        Platform_body = world.createBody(bodyDef_static);
        Platform_body.setUserData("Platform");

        Sign_body = world.createBody(sign_wireframe);
        Sign_body.setUserData("Sign");

        Portal_body = world.createBody(portal_wireframe);

        Water_body = world.createBody(water_wireframe);

        Spike_body = world.createBody(spike_wireframe);

        shape = new PolygonShape();
        shape.setAsBox(6,8,new Vector2(0,0),0);
        plat_shape = new PolygonShape();
        plat_shape.setAsBox(8,8);
        water_shape = new PolygonShape();
        water_shape.setAsBox(8,8,new Vector2(0,-4),0);
        spike_shape = new PolygonShape();
        spike_shape.set(vertices);

        //Fixture Definition
        fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 0.5f;
        fixtureDef.friction = 0f;
        fixtureDef.restitution = 0f;

        fixtureDef_2 = new FixtureDef();
        fixtureDef_2.shape = plat_shape;
        fixtureDef_2.density = 0.5f;
        fixtureDef_2.friction = 0.1f;
        fixtureDef_2.restitution = 0.1f;
        fixtureDef_2.filter.categoryBits = 0x0002;
        fixtureDef_2.filter.maskBits = 0xFFF;

        sign_fixtureDef = new FixtureDef();
        sign_fixtureDef.shape = plat_shape;
        sign_fixtureDef.isSensor = true;
        sign_fixtureDef.filter.categoryBits = 0x0003;

        portal_fixtureDef = new FixtureDef();
        portal_fixtureDef.shape = shape;
        portal_fixtureDef.isSensor = true;
        portal_fixtureDef.filter.categoryBits = 0x0004;

        water_fixtureDef = new FixtureDef();
        water_fixtureDef.shape = water_shape;
        water_fixtureDef.isSensor = true;
        water_fixtureDef.filter.categoryBits = 0x0005;

        spike_fixtureDef = new FixtureDef();
        spike_fixtureDef.shape = spike_shape;
        spike_fixtureDef.isSensor = true;
        spike_fixtureDef.filter.categoryBits = 0x0006;

        fixture = Player_body.createFixture(fixtureDef);
        fixture_1 = Platform_body.createFixture(fixtureDef_2);
        sign_fixture = Sign_body.createFixture(sign_fixtureDef);
        portal_fixture = Portal_body.createFixture(portal_fixtureDef);
        water_fixture = Water_body.createFixture(water_fixtureDef);
        spike_fixture = Spike_body.createFixture(spike_fixtureDef);
    }
    public void dispose_physics() {

        shape.dispose();
        plat_shape.dispose();
        spike_shape.dispose();
        world.dispose();

    }

}
