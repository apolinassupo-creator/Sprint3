package io.github.Polina.Object;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.TimeUtils;

import io.github.Polina.Const.MainSetting;

public class ShipObject extends GameObject {

    long lastShotTime;
    public static int livesLeft;
        public ShipObject( int x, int y, int width, int height,String texturePath, World world){
            super(texturePath, x, y, width, height, MainSetting.SHIP_BIT, world);
            body.setLinearDamping(10);
            livesLeft = 3;
        }
        public void move(Vector3 vector3) {
            body.applyForceToCenter(new Vector2(
                    (vector3.x - getX()) * MainSetting.SHIP_FORCE_RATIO,
                    (vector3.y - getY()) * MainSetting.SHIP_FORCE_RATIO),
                true
            );
        }
        void putInFrame() {
            if (getY() > (MainSetting.SCREEN_HEIGHT / 2f - height / 2f)) {
                setY(MainSetting.SCREEN_HEIGHT / 2 - height / 2);
            }
            if (getY() <= (height / 2f)) {
                setY(height / 2);
            }
            if (getX() < (-width / 2f)) {
                setX(MainSetting.SCREEN_WIDTH);
            }
            if (getX() > (MainSetting.SCREEN_WIDTH + width / 2f)) {
                setX(0);
            }
        }
        public boolean needToShoot() {
            if (TimeUtils.millis() - lastShotTime >= MainSetting.SHOOTING_COOL_DOWN){
                lastShotTime = TimeUtils.millis();
            return true;
            }
            return false;
        }
        public int getLivesLeft() {
            return livesLeft;
        }

        @Override
        public void draw(SpriteBatch batch) {
            putInFrame();
            super.draw(batch);
        }
        @Override
        public void hit(){
            livesLeft-=1;
        }
        public boolean isAlive() {
            return livesLeft > 0;
        }
    }

