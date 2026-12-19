package io.github.Polina.ImageView;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class TextView extends View{

    protected BitmapFont font;
    protected String text;
    Batch batch;
    GlyphLayout glyphLayout;

    public TextView(BitmapFont font, float x, float y, float width, float height, String text) {
        super(x,y,width,height);
        this.font= font;
        this.text = text;

        glyphLayout = new GlyphLayout(font, text);
    }
    public void setText(String text) {
        this.text = text;
        glyphLayout = new GlyphLayout(font, text);
        width = glyphLayout.width;
        height = glyphLayout.height;
    }
    public void draw(SpriteBatch batch){
        font.draw(batch, text, x,y);
    }
    @Override
    public void dispose(){

    }

}
