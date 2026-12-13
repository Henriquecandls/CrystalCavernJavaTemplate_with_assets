package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;


public class Tool extends AnimatedSprite {


    private static float upMovementSpeed = 550f;


    public Tool(SpriteBatch batch, float x, float y) {
        super(batch, x, y);
        scale = 0.2f;
    }


    @Override
    public void create() {
        createAnimator("tool.png");
    }

    //up tempo
    @Override
    public void update(float delta) {
        y += upMovementSpeed * delta;
        updateBoundingBox();
    }


    public boolean isOutsideScreen(float screenHeight) {
        return y > screenHeight;
    }
}
