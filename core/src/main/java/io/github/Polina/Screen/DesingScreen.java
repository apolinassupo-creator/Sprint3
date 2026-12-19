package io.github.Polina.Screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.Polina.Const.GameResources;
import io.github.Polina.ImageView.ButtonView;
import io.github.Polina.ImageView.MovingBackgroundView;
import io.github.Polina.Main;
import io.github.Polina.Manager.MemoryManager;

public class DesingScreen extends ScreenAdapter{
    MovingBackgroundView movingBackgroundView;
    Main myGdxGame;
    ButtonView blue;
    ButtonView red;
    ButtonView white;
    ButtonView back;
    public DesingScreen(Main myGdxGame){
        this.myGdxGame = myGdxGame;
        blue = new ButtonView(0,230,330,330, GameResources.SHIP_DESING3);
        red = new ButtonView(370, 230, 330,330, GameResources.SHIP_DESING2);
        white = new ButtonView(220, 700, 330,330, GameResources.SHIP_DESING1);
        back = new ButtonView(0,0,200,100,myGdxGame.commonBlackFont,GameResources.BUTTON_LONG_BG_IMG_PATH, "BACK");
        movingBackgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);
    }
    private void handleInput() {
        if(Gdx.input.justTouched()){
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(),Gdx.input.getY(),0));
                if(blue.isHit(myGdxGame.touch.x, myGdxGame.touch.y)){
                    MemoryManager.saveSelectedSkin(0);
                }
                if(red.isHit(myGdxGame.touch.x, myGdxGame.touch.y)){
                    MemoryManager.saveSelectedSkin(1);
                }
                if(white.isHit(myGdxGame.touch.x, myGdxGame.touch.y)){
                    MemoryManager.saveSelectedSkin(2);
                }
                if(back.isHit(myGdxGame.touch.x, myGdxGame.touch.y)){
                    myGdxGame.setScreen(myGdxGame.menuScreen);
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
        blue.draw(myGdxGame.batch);
        red.draw(myGdxGame.batch);
        white.draw(myGdxGame.batch);
        back.draw(myGdxGame.batch);
        myGdxGame.batch.end();
    }

    public void dispose() {
       movingBackgroundView.dispose();
       blue.dispose();
       red.dispose();
       white.dispose();
       back.dispose();
    }
}
