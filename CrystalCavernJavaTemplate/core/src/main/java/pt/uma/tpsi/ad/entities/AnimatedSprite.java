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
    protected float scale = 1f;
    protected boolean collided;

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

    protected void updateBoundingBox() {
        float width = animator == null ? 64 : animator.getWidth() * scale;
        float height = animator == null ? 64 : animator.getHeight() * scale;
        boundingBox.set(x, y, width, height);
    }

    public Rectangle getBoundingBox() {
        updateBoundingBox();
        return boundingBox;
    }

    @Override
    public boolean collided(Player player) {
        return player != null && collidedWith(player);
    }

    public boolean collidedWith(AnimatedSprite other) {
        if (other == null) {
            return false;
        }

        boolean collision = getBoundingBox().overlaps(other.getBoundingBox());
        if (collision) {
            collided = true;
            other.collided = true;
        }
        return collision;
    }

    public void setCollision(boolean collision) {
        this.collided = collision;
    }

    public boolean hasCollision() {
        return collided;
    }

    public void render() {
        if (animator != null) {
            animator.render(x, y, animator.getWidth() * scale, animator.getHeight() * scale);
        }
    }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        updateBoundingBox();
    }

    public int getPoints() {
        return 0;
    }

    public void dispose() {
        if (animator != null) {
            animator.dispose();
        }
    }
}
