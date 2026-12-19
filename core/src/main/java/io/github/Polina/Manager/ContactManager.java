package io.github.Polina.Manager;

import com.badlogic.gdx.physics.box2d.Contact;
import com.badlogic.gdx.physics.box2d.ContactImpulse;
import com.badlogic.gdx.physics.box2d.ContactListener;
import com.badlogic.gdx.physics.box2d.Fixture;
import com.badlogic.gdx.physics.box2d.Manifold;
import com.badlogic.gdx.physics.box2d.World;

import io.github.Polina.Const.MainSetting;
import io.github.Polina.Object.GameObject;

public class ContactManager {
    World world;

    public ContactManager(World world) {
        this.world = world;

        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {
                Fixture fixA = contact.getFixtureA();
                Fixture fixB = contact.getFixtureB();

                int cDef = fixA.getFilterData().categoryBits;
                int cDef2 = fixB.getFilterData().categoryBits;

                if(cDef == MainSetting.TRASH_BIT && cDef2 == MainSetting.BULLET_BIT
                    || cDef2 == MainSetting.TRASH_BIT && cDef == MainSetting.BULLET_BIT
                    || cDef == MainSetting.TRASH_BIT && cDef2 == MainSetting.SHIP_BIT
                    || cDef2 == MainSetting.TRASH_BIT && cDef == MainSetting.SHIP_BIT
                    || cDef2==MainSetting.TRASH2_BIT && cDef == MainSetting.BULLET_BIT){
                    ((GameObject) fixA.getUserData()).hit();
                    ((GameObject) fixB.getUserData()).hit();
                }
                // код, выполнияющийся в момент начала контакта
            }

            @Override
            public void endContact(Contact contact) {
                // код, выполняющийся после завершения контакта
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {
                // код, выполняющийся перед вычислением всех контактоа
            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {
                // код, выполняющийся сразу после вычислений контактов
            }
        });
    }
}

