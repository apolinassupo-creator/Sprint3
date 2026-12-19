package io.github.Polina.ImageView;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import io.github.Polina.Const.GameResources;
import io.github.Polina.Object.ShipObject;

public class LiveView extends View{
    private final static int livePadding = 36;

    private Texture texture;

    private int leftLives;

    public LiveView(float x, float y, float width, float height) {
        super(x, y, width, height);
        texture = new Texture(GameResources.LIVE_IMG_PATH);
        leftLives = 0;
    }

    public void setLeftLives(int leftLives) {
        this.leftLives = leftLives;
    }

    @Override
    public void draw(SpriteBatch batch) {
        if (leftLives > 0) batch.draw(texture, x, y, width, height);
        if (leftLives > 1) batch.draw(texture, x + (texture.getWidth() + livePadding), y, width, height);
        if (leftLives > 2) batch.draw(texture, x + 2 * (texture.getWidth() + livePadding), y, width, height);
    }

    @Override
    public void dispose() {
        texture.dispose();
    }

}
