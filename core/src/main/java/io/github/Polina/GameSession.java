package io.github.Polina;

import com.badlogic.gdx.utils.TimeUtils;

import java.util.ArrayList;

import io.github.Polina.Const.MainSetting;
import io.github.Polina.Manager.MemoryManager;
import io.github.Polina.Screen.GameState;

public class GameSession {

    long nextTrashSpawnTime;
    long nextTrash2SpawnTime;
    long sessionStartTime;
    public GameState state;
    long pauseStartTime;
    int destructedTrashNumber;
    public void endGame(){
        state = GameState.ENDED;
        ArrayList<Integer> recordsTable = MemoryManager.loadRecordsTable();
        if(recordsTable==null){
            recordsTable = new ArrayList<>();
        }
        if (!recordsTable.contains(getScore())) {
            int foundIdx = 0;
            for (; foundIdx < recordsTable.size(); foundIdx++) {
                if (recordsTable.get(foundIdx) < getScore()) break;
            }
            recordsTable.add(foundIdx, getScore());
        }
        MemoryManager.saveTableOfRecords(recordsTable);
    }
    public void startGame(){
        destructedTrashNumber = 0;
        state = GameState.PLAYING;
        sessionStartTime = TimeUtils.millis();
        nextTrashSpawnTime = sessionStartTime + (long) (MainSetting.STARTING_TRASH_APPEARANCE_COOL_DOWN
            * getTrashPeriodCoolDown());
        nextTrash2SpawnTime = sessionStartTime + (long) (MainSetting.STARTING_TRASH2_APPEARANCE_COOL_DOWN
            * getTrashPeriodCoolDown());
    }
    public void pauseGame(){
            state = GameState.PAUSED;
            pauseStartTime = TimeUtils.millis();
    }
    public void resumeGame(){
        state = GameState.PLAYING;
        sessionStartTime +=TimeUtils.millis()-pauseStartTime;
    }
    public boolean shouldSpawnTrash() {
        if (nextTrashSpawnTime <= TimeUtils.millis()) {
            nextTrashSpawnTime = TimeUtils.millis() + (long) (MainSetting.STARTING_TRASH_APPEARANCE_COOL_DOWN
                * getTrashPeriodCoolDown());
            return true;
        }
        return false;
    }
    public boolean shouldSpawnExtra() {
        if (nextTrash2SpawnTime <= TimeUtils.millis()) {
            nextTrash2SpawnTime = TimeUtils.millis() + (long) (MainSetting.STARTING_TRASH2_APPEARANCE_COOL_DOWN
                * getTrashPeriodCoolDown());
            return true;
        }
        return false;

    }
    public void  destructedTrashNumber(){
        destructedTrashNumber+=3;
    }
    public void  destructedTrash2Number(){
        destructedTrashNumber+=1;
    }
    public int getScore() {
        return  destructedTrashNumber;
    }

    private float getTrashPeriodCoolDown() {
        return (float) Math.exp(-0.001 * (TimeUtils.millis() - sessionStartTime) / 100);
    }
}
