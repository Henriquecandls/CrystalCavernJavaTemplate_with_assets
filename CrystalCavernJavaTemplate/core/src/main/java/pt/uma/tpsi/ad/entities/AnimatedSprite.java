package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import pt.uma.tpsi.ad.game.Animator;

public abstract class AnimatedSprite implements Collision {

    protected float x;
    protected float y;
    protected Animator animator;
    protected Rectangle boundingBox;
    protected SpriteBatch batch;
    protected boolean falling = true;
    protected float fallingSpeed = 240f;
    private boolean collision;

    protected AnimatedSprite(SpriteBatch batch, float x, float y) {
        this.batch = batch;
        this.x = x;
        this.y = y;
        this.boundingBox = new Rectangle(x, y, 64, 64);
    }

    public abstract void create();

    public abstract void update(float delta);

    protected void createAnimator(String path) {
        animator = new Animator(batch, path, 4, 1);
        animator.create();
        updateBoundingBox();
    }

    protected void updateFalling(float delta) {
        if (falling) {
            y -= fallingSpeed * delta;
        }
        updateBoundingBox();
    }

    protected void updateBoundingBox() {
        float width = animator == null ? 64 : animator.getWidth();
        float height = animator == null ? 64 : animator.getHeight();
        boundingBox.set(x, y, width, height);
    }

    public Rectangle getBoundingBox() {
        updateBoundingBox();
        return boundingBox;
    }

    @Override
    public boolean collided(Player player) {
        return player != null && getBoundingBox().overlaps(player.getBoundingBox());
    }

    public void setCollision(boolean collision) {
        this.collision = collision;
    }

    public boolean hasCollision() {
        return collision;
    }

    public void render() {
        if (animator != null) {
            animator.render(x, y);
        }
    }

    public void dispose() {
        if (animator != null) {
            animator.dispose();
        }
    }
}
