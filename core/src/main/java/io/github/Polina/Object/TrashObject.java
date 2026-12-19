package io.github.Polina.Object;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import java.util.Random;

import io.github.Polina.Const.MainSetting;

public class TrashObject extends GameObject {
    private int livesLeft;

    private static final int paddingHorizontal = 30;

    public TrashObject(int width, int height, String texturePath, World world) {
        super(texturePath, width / 2 + paddingHorizontal + (new Random()).nextInt((MainSetting.SCREEN_WIDTH - 2 * paddingHorizontal - width)), MainSetting.SCREEN_HEIGHT + height / 2, width, height, MainSetting.TRASH_BIT, world);
        livesLeft = 1;
        body.setLinearVelocity(new Vector2(0, -MainSetting.TRASH_VELOCITY));

    }

    public TrashObject(int width, int height, String texturePath, World world, int lives, float velocity) {
        super(texturePath, width / 2 + paddingHorizontal + new Random().nextInt(MainSetting.SCREEN_WIDTH - 2 * paddingHorizontal - width), MainSetting.SCREEN_HEIGHT + height / 2, width, height, MainSetting.TRASH_BIT, world);

        livesLeft = lives;
        body.setLinearVelocity(new Vector2(0, -velocity));
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }

    @Override
    public void hit() {
        livesLeft -= 1;
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }

}
