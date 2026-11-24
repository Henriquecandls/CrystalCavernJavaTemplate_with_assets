package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class BackgroundManagement {
    private final Texture background;
    private final Sprite sprite;

    public BackgroundManagement(SpriteBatch batch) {
        background = new Texture("bg.png");
        sprite = new Sprite(background);
        sprite.setPosition(0, 0);
        sprite.setSize(1280, 720);
    }

    public void render(SpriteBatch batch) {
        sprite.draw(batch);
    }

    public void dispose() {
        background.dispose();
    }
}
