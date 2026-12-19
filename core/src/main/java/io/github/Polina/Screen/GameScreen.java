
package io.github.Polina.Screen;
import static io.github.Polina.Const.GameResources.FONT_PATH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import java.util.ArrayList;

import io.github.Polina.ImageView.ButtonView;
import io.github.Polina.ImageView.ImageView;
import io.github.Polina.ImageView.LiveView;
import io.github.Polina.ImageView.RecordsListView;
import io.github.Polina.ImageView.TextView;
import io.github.Polina.Manager.ContactManager;
import io.github.Polina.Const.GameResources;
import io.github.Polina.GameSession;
import io.github.Polina.Main;
import io.github.Polina.Const.MainSetting;
import io.github.Polina.ImageView.MovingBackgroundView;
import io.github.Polina.Manager.MemoryManager;
import io.github.Polina.Object.BulletObject;
import io.github.Polina.Object.ShipObject;
import io.github.Polina.Object.TrashExtra;
import io.github.Polina.Object.TrashObject;

public class GameScreen extends ScreenAdapter {
    TextView scoreTextView;
    MovingBackgroundView backgroundView;
    GameSession gameSession;
    LiveView liveView;
    ImageView topBlackoutView;
    ButtonView homeButton;
    ButtonView restartButton;
    ButtonView continueButton;
    ImageView fullBlackoutView;
    Main myGdxGame;
    ButtonView pauseButton;
    ShipObject shipObject;
    ArrayList<TrashObject> trashArray;
    ArrayList<TrashExtra> extraArray;
    ArrayList<BulletObject> bulletArray;
    ContactManager contactManager;
    TextView recordsTextView;
    RecordsListView recordsListView;
    ButtonView homeButton2;

    public GameScreen(Main myGdxGame) {
        this.myGdxGame = myGdxGame;
        recordsListView = new RecordsListView(myGdxGame.commonWhiteFont, 750);
        recordsTextView = new TextView(myGdxGame.largeWhiteFont, 206, 842, 200, 200, "Last records");
        homeButton2 = new ButtonView(280, 360, 160, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_SHORT_BG_IMG_PATH, "Home");

        restartButton = new ButtonView(250, 280, 250, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_SHORT_BG_IMG_PATH, "RESTART");
        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);
        pauseButton = new ButtonView(605, 1200, 46, 54, GameResources.PAUSE_IMG_PATH);
        homeButton = new ButtonView(50, 700, 200, 100, myGdxGame.commonBlackFont, GameResources.BUTTON_PAUSE, "HOME");
        continueButton = new ButtonView(330, 700, 300, 100, myGdxGame.commonBlackFont, GameResources.BUTTON_PAUSE, "CONTINUE");
        scoreTextView = new TextView(myGdxGame.largeWhiteFont, 10, 50, 30, 30, FONT_PATH);
        liveView = new LiveView(350, 1200, 50, 50);

        fullBlackoutView = new ImageView(0, 0, MainSetting.SCREEN_WIDTH, MainSetting.SCREEN_HEIGHT, FONT_PATH, GameResources.FULL_BLACKOUT);
        topBlackoutView = new ImageView(0, 1180, MainSetting.SCREEN_WIDTH, 300, FONT_PATH, GameResources.BLACKOUT_TOP_IMG_PATH);
        contactManager = new ContactManager(myGdxGame.world);
        gameSession = new GameSession();
        bulletArray = new ArrayList<>();

        trashArray = new ArrayList<>();
        extraArray = new ArrayList<>();
        shipObject = new ShipObject(MainSetting.SCREEN_WIDTH / 2, 150, MainSetting.SHIP_WIDTH, MainSetting.SHIP_HEIGHT, getSelectedShipTexture(), myGdxGame.world);
    }

    @Override
    public void show() {
        restartGame();
    }

    @Override
    public void render(float delta) {
        handleInput();

        if (gameSession.state == GameState.PLAYING) {
            backgroundView.move();
            if (gameSession.shouldSpawnTrash()) {
                TrashObject trashObject = new TrashObject(MainSetting.TRASH_WIDTH, MainSetting.TRASH_HEIGHT, GameResources.TRASH_IMG_PATH, myGdxGame.world);
                trashArray.add(trashObject);
            }
            if (trashArray.size()<2 && gameSession.shouldSpawnExtra()) {
                TrashExtra trashExtra = new TrashExtra(MainSetting.TRASH_WIDTH + 10, MainSetting.TRASH_HEIGHT + 10, GameResources.EXTRA_TRASH, myGdxGame.world);
                extraArray.add(trashExtra);
            }
            if (shipObject.needToShoot()) {
                BulletObject laserBullet = new BulletObject(shipObject.getX(), shipObject.getY() + shipObject.height / 2, MainSetting.BULLET_WIDTH, MainSetting.BULLET_HEIGHT, GameResources.BULLET_IMG_PATH, myGdxGame.world);
                bulletArray.add(laserBullet);
                if (myGdxGame.audioManager.isSoundOn) myGdxGame.audioManager.shootSound.play();
            }
            if (!shipObject.isAlive()) {
                gameSession.endGame();
                recordsListView.setRecords(MemoryManager.loadRecordsTable());
            } else {
                updateTrash();
                updateBullets();
                myGdxGame.stepWorld();
            }
            //backgroundView.move();
            scoreTextView.setText("Score: " + gameSession.getScore());
            liveView.setLeftLives(shipObject.getLivesLeft());
        }

        draw();
    }
    private String getSelectedShipTexture() {
        int skinId = MemoryManager.loadSelectedSkin();
        System.out.println(skinId);

        switch (skinId) {
            case 0:
                return "textures/BlueShip.png";

            case 1:
                return "textures/RedShip.png";

            case 2:
                return "textures/BlackShip.png";

            default:
                return GameResources.SHIP_IMG_PATH;
        }
    }

    private void restartGame() {
        clearObjects();

        if (shipObject != null) {
            myGdxGame.world.destroyBody(shipObject.body);
        }

        shipObject = new ShipObject(MainSetting.SCREEN_WIDTH / 2, 150, MainSetting.SHIP_WIDTH, MainSetting.SHIP_HEIGHT, getSelectedShipTexture(), myGdxGame.world);

        gameSession.startGame();
    }

    private void handleInput() {
        if (Gdx.input.isTouched()) {
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
            switch (gameSession.state) {
                case PLAYING:
                    if (pauseButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                        gameSession.pauseGame();
                    }
                    shipObject.move(myGdxGame.touch);
                    break;

                case PAUSED:
                    if (continueButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                        gameSession.resumeGame();
                    }
                    if (homeButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                        myGdxGame.setScreen(myGdxGame.menuScreen);
                    }
                    break;
                case ENDED:
                    if (homeButton2.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {
                        myGdxGame.setScreen(myGdxGame.menuScreen);
                    }
                    if (restartButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)){
                        myGdxGame.setScreen(myGdxGame.gameScreen);
                    }
                    break;
            }
        }

    }

    private void draw() {

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        ScreenUtils.clear(Color.CLEAR);

        myGdxGame.batch.begin();
        backgroundView.draw(myGdxGame.batch);
        backgroundView.draw(myGdxGame.batch);
        shipObject.draw(myGdxGame.batch);
        for (TrashObject trash : trashArray) trash.draw(myGdxGame.batch);
        for (TrashExtra trash : extraArray) trash.draw(myGdxGame.batch);
        System.out.println("Trash count: " + trashArray.size());
        System.out.println("Extra count: " + extraArray.size());
        for (BulletObject bullet : bulletArray) bullet.draw(myGdxGame.batch);
        //Score
        scoreTextView.draw(myGdxGame.batch);
        topBlackoutView.draw(myGdxGame.batch);
        liveView.draw(myGdxGame.batch);
        pauseButton.draw(myGdxGame.batch);
        //Pause
        if (gameSession.state == GameState.PAUSED) {
            fullBlackoutView.draw(myGdxGame.batch);
            homeButton.draw(myGdxGame.batch);
            continueButton.draw(myGdxGame.batch);
        }
        else if (gameSession.state == GameState.ENDED) {
            fullBlackoutView.draw(myGdxGame.batch);
            recordsTextView.draw(myGdxGame.batch);
            recordsListView.draw(myGdxGame.batch);
            homeButton2.draw(myGdxGame.batch);
            restartButton.draw(myGdxGame.batch);
        }

        myGdxGame.batch.end();
    }

    private void clearObjects() {
        for (TrashObject trash : trashArray) {
            myGdxGame.world.destroyBody(trash.body);
        }
        trashArray.clear();

        for (TrashExtra extra : extraArray) {
            myGdxGame.world.destroyBody(extra.body);
        }
        extraArray.clear();

        for (BulletObject bullet : bulletArray) {
            myGdxGame.world.destroyBody(bullet.body);
        }
        bulletArray.clear();
    }

    private void updateTrash() {
        for (int i = 0; i < trashArray.size(); i++) {

            boolean hasToBeDestroyed = !trashArray.get(i).isAlive() || !trashArray.get(i).isInFrame();

            if (!trashArray.get(i).isAlive()) {
                gameSession.destructedTrashNumber();
                if (myGdxGame.audioManager.isSoundOn)
                    myGdxGame.audioManager.explosionSound.play(0.2f);
            }

            if (hasToBeDestroyed) {
                myGdxGame.world.destroyBody(trashArray.get(i).body);
                trashArray.remove(i--);
            }
        }
        for (int i = 0; i < extraArray.size(); i++) {

            boolean hasToBeDestroyed = !extraArray.get(i).isAlive() || !extraArray.get(i).isInFrame();

            if (!extraArray.get(i).isAlive()) {
                gameSession.destructedTrash2Number();
                if (myGdxGame.audioManager.isSoundOn)
                    myGdxGame.audioManager.destroy.play(0.2f);
            }

            if (hasToBeDestroyed) {
                myGdxGame.world.destroyBody(extraArray.get(i).body);
                extraArray.remove(i--);
            }
        }
    }

    private void updateBullets() {
        for (int i = 0; i < bulletArray.size(); i++) {
            if (bulletArray.get(i).hasToBeDestroyed()) {
                myGdxGame.world.destroyBody(bulletArray.get(i).body);
                bulletArray.remove(i--);
            }
        }
    }

}
