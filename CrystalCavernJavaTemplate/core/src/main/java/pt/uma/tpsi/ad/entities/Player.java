
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Representa o jogador controlado pelo utilizador.
 */
public class Player extends AnimatedSprite {

    private static float groundPositionY = 10f;//y
    private static float initialJumpUpVelocity = 650f;
    private static float gravityAcceleration = 1800f;
    private float currentUpVelocity;
    private boolean toolRequested;
//xy
    public Player(SpriteBatch batch) {
        super(batch, 100, groundPositionY);
    }

    @Override
    public void create() {
        createAnimator("player.png");
    }


    @Override
    public void update(float delta) {
        handleInput(delta);

        if (y > groundPositionY || currentUpVelocity > 0) {

            y += currentUpVelocity * delta;

            currentUpVelocity -= gravityAcceleration * delta;

            if (y <= groundPositionY) {
                y = groundPositionY;
                currentUpVelocity = 0;
            }
        }
        updateBoundingBox();
    }

    //setFlip

    public void handleInput(float delta) {
        float movementSpeedRightOrLeft = 300f;

        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            animator.setFlip(false);
            x = Math.min(x + movementSpeedRightOrLeft * delta,
                Math.max(0, Gdx.graphics.getWidth() - animator.getWidth() * scale));
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            animator.setFlip(true);
            x = Math.max(x - movementSpeedRightOrLeft * delta, 0);
        }

        if ((Gdx.input.isKeyJustPressed(Input.Keys.UP)
            || Gdx.input.isKeyJustPressed(Input.Keys.W)) && y <= groundPositionY) {
            currentUpVelocity = initialJumpUpVelocity;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            toolRequested = true;
        }
    }


    public boolean launchToolRequested() {
        boolean requested = toolRequested;
        toolRequested = false;
        return requested;
    }


    public void reset() {
        x = 100;
        y = groundPositionY;
        currentUpVelocity = 0;
        toolRequested = false;
        collided = false;
        animator.setFlip(false);
        updateBoundingBox();
    }
}
