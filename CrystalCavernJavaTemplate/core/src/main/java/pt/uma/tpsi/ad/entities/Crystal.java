package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** A collectible crystal. */
public class Crystal extends AnimatedSprite {

    public Crystal(SpriteBatch batch) {
        this(batch, 150, 150);
    }

    public Crystal(SpriteBatch batch, float x, float y) {
        super(batch, x, y);
    }

    @Override
    public void create() {
        createAnimator("crystal.png");
    }

    @Override
    public void update(float delta) {
        updateFalling(delta);
    }
}
