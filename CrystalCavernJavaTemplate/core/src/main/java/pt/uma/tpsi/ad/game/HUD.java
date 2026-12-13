package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * .
 */
public class HUD {

    private BitmapFont font;

    public HUD(BitmapFont font) {
        this.font = font;
    }


    public void render(SpriteBatch batch, int lives, int score, int crystalsCollected) {
        font.draw(batch, "Vida: " + lives, 24, 690);
        font.draw(batch, "Pontuacao: " + score, 24, 660);
        font.draw(batch, "Cristais: " + crystalsCollected + "/10", 24, 630);
    }
}
