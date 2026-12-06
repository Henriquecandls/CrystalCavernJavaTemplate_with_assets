
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Creature extends AnimatedSprite {

    public Creature(SpriteBatch batch) {
        this(batch, 100, 200);
    }

    public Creature(SpriteBatch batch, float x, float y) {
        super(batch, x, y);
    }

    @Override
    public void create() {
        createAnimator("creature.png");
    }

    @Override
    public void update(float delta) {
        updateFalling(delta);
    }
}
