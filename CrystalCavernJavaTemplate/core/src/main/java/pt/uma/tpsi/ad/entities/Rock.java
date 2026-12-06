package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/** TODO: design and implement a falling rock. */

public class Rock extends AnimatedSprite {

    public Rock(SpriteBatch batch) {
        this(batch, 250, 350);
    }

    public Rock(SpriteBatch batch, float x, float y) {
        super(batch, x, y);
    }

    @Override
    public void create() {
        createAnimator("rock.png");
    }

    @Override
    public void update(float delta) {
        updateFalling(delta);
    }
}
