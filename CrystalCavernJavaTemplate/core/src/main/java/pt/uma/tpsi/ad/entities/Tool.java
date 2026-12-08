package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Tool extends AnimatedSprite {

    private static final float TOOL_SPEED = 550f;

    public Tool(SpriteBatch batch, float x, float y) {
        super(batch, x, y);
        scale = 0.2f;
    }

    @Override
    public void create() {
        createAnimator("tool.png");
    }

    @Override
    public void update(float delta) {
        y += TOOL_SPEED * delta;
        updateBoundingBox();
    }

    public boolean isOutsideScreen(float screenHeight) {
        return y > screenHeight;
    }
}
