
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player extends AnimatedSprite {

    public Player(SpriteBatch batch) {
        super(batch, 100, 10);
        falling = false;
    }

    @Override
    public void create() {
        createAnimator("player.png");
    }

    @Override
    public void update(float delta) {
        handleInput(delta);
    }

    public void handleInput(float delta) {
        float speed = 300f;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            x = Math.min(x + speed * delta, Gdx.graphics.getWidth() - animator.getWidth());
        }

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            x = Math.max(x - speed * delta, 0);
        }

        updateBoundingBox();
    }
}
