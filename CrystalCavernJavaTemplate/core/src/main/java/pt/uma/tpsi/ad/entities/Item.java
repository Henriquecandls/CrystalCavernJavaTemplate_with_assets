
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import pt.uma.tpsi.ad.game.Animator;
import java.util.Random;

/**
 * 
 */
public abstract class Item implements Collision {


    protected Animator animator;
    protected SpriteBatch batch;
    protected int x, y;
    protected int yspeed;
    protected boolean collision;
    protected Rectangle boundingBox;

    
    public Item(SpriteBatch batch, int x, int y) {
        this.batch = batch;
        this.x = x;
        this.y = y;
        this.yspeed = new Random().nextInt(10) + 5;
        this.boundingBox = new Rectangle(x, y, 64, 64);
    }

    
    public abstract void create();

    
    @Override
    public boolean collided(Player player) {
        return player != null && getBoundingBox().overlaps(player.getBoundingBox());
    }

    
    public void update() {
        y -= yspeed;
        boundingBox.setPosition(x, y);
    }

    
    public void render() {
        if (animator != null) {
            animator.render(x, y);
        }
    }

   
    public Rectangle getBoundingBox() {
        boundingBox.setPosition(x, y);
        return boundingBox;
    }

    
    public void setCollision(boolean collision) {
        this.collision = collision;
    }
}
