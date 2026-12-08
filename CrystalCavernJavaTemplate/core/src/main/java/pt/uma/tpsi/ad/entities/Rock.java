package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Rock extends FallingItem {

    public Rock(SpriteBatch batch) {
        this(batch, 250, 350, 220f);
    }

    public Rock(SpriteBatch batch, float x, float y) {
        this(batch, x, y, 220f);
    }

    public Rock(SpriteBatch batch, float x, float y, float fallingSpeed) {
        super(batch, x, y, fallingSpeed);
    }

    @Override
    public void create() {
        createAnimator("rock.png");
    }

}
