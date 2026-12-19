package io.github.Polina.ImageView;

import static io.github.Polina.Const.MainSetting.SCREEN_HEIGHT;
import static io.github.Polina.Const.MainSetting.SCREEN_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.Polina.Const.MainSetting;

public class MovingBackgroundView extends View {
    Texture texture;
    int texture1Y;
    int texture2Y;
    int speed = 2;
    public MovingBackgroundView(String pathToTexture){
        super(0, 0, 200,200);
        this.width = SCREEN_WIDTH;
        this.height= SCREEN_HEIGHT;
        texture1Y = 0;
        texture2Y = MainSetting.SCREEN_HEIGHT;
        texture = new Texture(pathToTexture);

    }
    public void move() {
        texture1Y -= speed;
        texture2Y -= speed;
        if (texture1Y <= -MainSetting.SCREEN_HEIGHT) {
            texture1Y = MainSetting.SCREEN_HEIGHT;
        }
        if (texture2Y <= -MainSetting.SCREEN_HEIGHT) {
            texture2Y = MainSetting.SCREEN_HEIGHT;
        }
    }
    @Override
    public void draw(SpriteBatch batch){
        batch.draw(texture, 0, texture1Y, MainSetting.SCREEN_WIDTH, SCREEN_HEIGHT);
        batch.draw(texture, 0, texture2Y, MainSetting.SCREEN_WIDTH, SCREEN_HEIGHT);

    }
    @ Override public void dispose(){
        texture.dispose();
    }
}
