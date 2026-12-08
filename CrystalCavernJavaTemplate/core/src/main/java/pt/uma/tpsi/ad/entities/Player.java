
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player extends AnimatedSprite {

    private static final float GROUND_Y = 10f;
    private static final float JUMP_SPEED = 650f;
    private static final float GRAVITY = 1800f;
    private float verticalSpeed;
    private boolean toolRequested;

    public Player(SpriteBatch batch) {
        super(batch, 100, GROUND_Y);
    }

    @Override
    public void create() {
        createAnimator("player.png");
    }

    @Override
    public void update(float delta) {
        handleInput(delta);
        if (y > GROUND_Y || verticalSpeed > 0) {
            y += verticalSpeed * delta;
            verticalSpeed -= GRAVITY * delta;
            if (y <= GROUND_Y) {
                y = GROUND_Y;
                verticalSpeed = 0;
            }
        }
        updateBoundingBox();
    }

    public void handleInput(float delta) {
        float speed = 300f;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x = Math.min(x + speed * delta,
                Math.max(0, Gdx.graphics.getWidth() - animator.getWidth() * scale));
        }

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x = Math.max(x - speed * delta, 0);
        }

        if ((Gdx.input.isKeyJustPressed(Input.Keys.UP)
            || Gdx.input.isKeyJustPressed(Input.Keys.W)) && y <= GROUND_Y) {
            verticalSpeed = JUMP_SPEED;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            toolRequested = true;
        }
    }

    public boolean consumeToolRequest() {
        boolean requested = toolRequested;
        toolRequested = false;
        return requested;
    }

    public void reset() {
        x = 100;
        y = GROUND_Y;
        verticalSpeed = 0;
        toolRequested = false;
        collided = false;
        updateBoundingBox();
    }
}
