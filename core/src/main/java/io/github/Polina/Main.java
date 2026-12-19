package io.github.Polina;

import static io.github.Polina.Const.MainSetting.POSITION_ITERATIONS;
import static io.github.Polina.Const.MainSetting.STEP_TIME;
import static io.github.Polina.Const.MainSetting.VELOCITY_ITERATIONS;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;

import io.github.Polina.Const.GameResources;
import io.github.Polina.Const.MainSetting;
import io.github.Polina.ImageView.FontBuilder;
import io.github.Polina.Manager.AudioManager;
import io.github.Polina.Screen.DesingScreen;
import io.github.Polina.Screen.GameScreen;
import io.github.Polina.Screen.MenuScreen;
import io.github.Polina.Screen.SettingsScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
    public AudioManager audioManager;
    public SettingsScreen settingsScreen;
    public World world;
    public MenuScreen menuScreen;
    public DesingScreen desingScreen;
    public BitmapFont commonWhiteFont;
    public BitmapFont commonBlackFont;
    public BitmapFont largeWhiteFont;
    public Vector3 touch;
    public SpriteBatch batch;
    public OrthographicCamera camera;

    public GameScreen gameScreen;

    float accumulator = 0;

    @Override
    public void create() {

        Box2D.init();
        audioManager = new AudioManager();
        world = new World(new Vector2(0, 0), true);
        commonWhiteFont = FontBuilder.generate(45, Color.WHITE, GameResources.FONT_PATH);
        largeWhiteFont = FontBuilder.generate(50, Color.WHITE, GameResources.FONT_PATH);
        commonBlackFont = FontBuilder.generate(48, Color.NAVY, GameResources.FONT_PATH);
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, MainSetting.SCREEN_WIDTH, MainSetting.SCREEN_HEIGHT);

        settingsScreen = new SettingsScreen(this);
        gameScreen = new GameScreen(this);
        menuScreen = new MenuScreen(this);
        desingScreen = new DesingScreen(this);

        setScreen(menuScreen);
    }

    @Override
    public void dispose() {
        batch.dispose();
        commonWhiteFont.dispose();
    }

    public void stepWorld() {
        float delta = Gdx.graphics.getDeltaTime();
        accumulator += Math.min(delta, 0.5f);

        if (accumulator >= STEP_TIME) {
            accumulator -= STEP_TIME;
            world.step(STEP_TIME, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
        }
    }
}
