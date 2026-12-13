package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** A collectible crystal. */
public class Crystal extends FallingItem {

    public Crystal(SpriteBatch batch) {

        this(batch, 150, 150, 180f);
    }

    public Crystal(SpriteBatch batch, float x, float y) {
        this(batch, x, y, 180f);
    }

    public Crystal(SpriteBatch batch, float x, float y, float fallingSpeed) {
        super(batch, x, y, fallingSpeed);
    }

    @Override
    public void create() {
        createAnimator("crystal.png");
    }

    @Override
    public int getPoints() {
        return 10;
    }
}
