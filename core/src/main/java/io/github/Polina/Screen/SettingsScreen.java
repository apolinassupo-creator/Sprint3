package io.github.Polina.Screen;

import static io.github.Polina.Const.GameResources.FONT_PATH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.Polina.Const.GameResources;
import io.github.Polina.ImageView.ButtonView;
import io.github.Polina.ImageView.ImageView;
import io.github.Polina.ImageView.MovingBackgroundView;
import io.github.Polina.ImageView.TextView;
import io.github.Polina.Main;
import io.github.Polina.Manager.AudioManager;
import io.github.Polina.Manager.MemoryManager;

public class SettingsScreen extends ScreenAdapter {

    Main myGdxGame;
    MovingBackgroundView movingBackground;
    ImageView cube_top;
    TextView titleTextView;
    ButtonView returnButton;
    TextView musicSettingView;
    TextView soundSettingView;
    TextView clearSettingView;

    public SettingsScreen(Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        titleTextView = new TextView(myGdxGame.largeWhiteFont, 256, 956, 0, 0, "Settings");
        cube_top = new ImageView(125, 350, 500, 500, FONT_PATH, GameResources.BLACKOUT_MIDDLE_IMG_PATH);
        movingBackground = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);
        musicSettingView = new TextView(myGdxGame.commonWhiteFont, 173, 717, 300, 30, "music: " + translateStateToText(MemoryManager.loadIsMusicOn()));
        soundSettingView = new TextView(myGdxGame.commonWhiteFont, 173, 658, 300, 30, "sound: " + translateStateToText(MemoryManager.loadIsSoundOn()));
        clearSettingView = new TextView(myGdxGame.commonWhiteFont, 173, 599, 300,30,"clear records");
        returnButton = new ButtonView(280, 447, 170, 80, myGdxGame.commonBlackFont, GameResources.BUTTON_SHORT_BG_IMG_PATH, "return");
    }

    @Override
    public void render(float delta) {
        handleInput();
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        myGdxGame.batch.begin();
        movingBackground.draw(myGdxGame.batch);
        cube_top.draw(myGdxGame.batch);
        titleTextView.draw(myGdxGame.batch);
        cube_top.draw(myGdxGame.batch);
        returnButton.draw(myGdxGame.batch);
        musicSettingView.draw(myGdxGame.batch);
        soundSettingView.draw(myGdxGame.batch);
        clearSettingView.draw(myGdxGame.batch);

        myGdxGame.batch.end();
    }

    void handleInput() {
        if (Gdx.input.justTouched()) {
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (musicSettingView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                System.out.println("ddd");
                MemoryManager.saveMusicSettings(!MemoryManager.loadIsMusicOn());
                musicSettingView.setText("music: " + translateStateToText(MemoryManager.loadIsMusicOn()));
                myGdxGame.audioManager.updateMusicFlag();
            }
            if (soundSettingView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                MemoryManager.saveSoundSettings(!MemoryManager.loadIsSoundOn());
                soundSettingView.setText("sound: " + translateStateToText(MemoryManager.loadIsSoundOn()));
                myGdxGame.audioManager.updateSoundFlag();
            }


            if (returnButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                myGdxGame.setScreen(myGdxGame.menuScreen);
            }
            if (clearSettingView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                System.out.println('a');
                    MemoryManager.saveTableOfRecords(new ArrayList<>());
            }
        }
    }

    private String translateStateToText(boolean state) {
        System.out.println(state);
        return state ? "ON" : "OFF";
    }
}
