package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 *speed
 */
public abstract class FallingItem extends AnimatedSprite {


    protected  float fallingSpeed;


    protected FallingItem(SpriteBatch batch, float x, float y, float fallingSpeed) {
        super(batch, x, y);
        this.fallingSpeed = fallingSpeed;
    }


    @Override
    public void update(float delta) {
        y -= fallingSpeed * delta;
        updateBoundingBox();
    }
}
