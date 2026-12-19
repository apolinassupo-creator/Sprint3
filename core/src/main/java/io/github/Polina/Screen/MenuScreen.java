package io.github.Polina.Screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.Polina.Const.GameResources;
import io.github.Polina.ImageView.ButtonView;
import io.github.Polina.ImageView.MovingBackgroundView;
import io.github.Polina.ImageView.TextView;
import io.github.Polina.Main;

public class MenuScreen extends ScreenAdapter {
    MovingBackgroundView movingBackgroundView;
    TextView textView;
    ButtonView start;
    ButtonView settings;
    ButtonView exit;
    ButtonView desing;
    Main myGdxGame;

    public MenuScreen(Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        desing = new ButtonView(140,300,200,100,myGdxGame.commonBlackFont,GameResources.BUTTON_LONG_BG_IMG_PATH, "Skin");
        start = new ButtonView(140, 646, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, "start");
        settings = new ButtonView(140, 551, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, "settings");
        exit = new ButtonView(140, 456, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, "exit");

        movingBackgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);
        textView = new TextView(myGdxGame.largeWhiteFont, 180, 960, 0, 0, "Space Cleaner");
    }

    private void handleInput() {
        if (Gdx.input.justTouched()) {
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            if (desing.isHit(myGdxGame.touch.x, myGdxGame.touch.y)){
                myGdxGame.setScreen(myGdxGame.desingScreen);
            }
            if (start.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                myGdxGame.setScreen(myGdxGame.gameScreen);
            }
            if (exit.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                Gdx.app.exit();
            }
            if (settings.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                myGdxGame.setScreen(myGdxGame.settingsScreen);
            }
        }
    }


    @Override
    public void render(float delta) {
        handleInput();
        ScreenUtils.clear(1, 1, 1, 1);

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        myGdxGame.batch.begin();
        movingBackgroundView.draw(myGdxGame.batch);
        textView.draw(myGdxGame.batch);
        desing.draw(myGdxGame.batch);
        exit.draw(myGdxGame.batch);
        settings.draw(myGdxGame.batch);
        start.draw(myGdxGame.batch);
        myGdxGame.batch.end();
    }
    public void dispose(){
        movingBackgroundView.dispose();
        textView.dispose();
        start.dispose();
        settings.dispose();
        exit.dispose();
        desing.dispose();
    }
}
