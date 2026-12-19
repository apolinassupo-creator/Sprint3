package io.github.Polina.Object;

import com.badlogic.gdx.physics.box2d.World;

import io.github.Polina.Const.MainSetting;

public class TrashExtra extends TrashObject {
    public TrashExtra(int width, int height, String texturePath, World world) {
        super(width, height, texturePath, world, 2,
            MainSetting.TRASH_VELOCITY);
    }

}

