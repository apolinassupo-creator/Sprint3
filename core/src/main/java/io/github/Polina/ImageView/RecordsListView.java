package io.github.Polina.ImageView;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

import java.util.ArrayList;

import io.github.Polina.Const.MainSetting;

public class RecordsListView extends TextView{
    public RecordsListView(BitmapFont font, float y){

        super(font, 0, y, 1000,1000,"");
    }
    public void setRecords(ArrayList<Integer> recordsList) {
        text = "";
        if (recordsList == null || recordsList.isEmpty()) {
            text = "No records yet";
        }
        else{
            int countOfRows = Math.min(recordsList.size(), 5);
            for (int i = 0; i < countOfRows; i++) {
                System.out.println(recordsList.get(i));
                text += (i + 1) + ". - " + recordsList.get(i) + "\n";
            }
        }

        GlyphLayout glyphLayout = new GlyphLayout(font, text);
        x = (MainSetting.SCREEN_WIDTH - glyphLayout.width) / 2;
    }
}
