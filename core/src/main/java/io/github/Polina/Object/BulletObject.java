package io.github.Polina.Object;

import static io.github.Polina.Const.MainSetting.BULLET_VELOCITY;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import io.github.Polina.Const.MainSetting;

public class BulletObject extends GameObject{
    public boolean wasHit;
    public BulletObject(int x, int y, int width, int height, String texturePath, World world){
        super(texturePath, x, y, width, height,MainSetting.BULLET_BIT, world);
        body.setLinearVelocity(new Vector2(0,BULLET_VELOCITY));
        body.setBullet(true);
        wasHit = false;
    }
    public boolean hasToBeDestroyed() {
        return wasHit || (getY() - height / 2 > MainSetting.SCREEN_HEIGHT);
    }
    @Override
    public void hit(){
        wasHit = true;
    }
}
