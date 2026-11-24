package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

/** TODO: design and implement a collectible crystal. */
public class Crystal {
    private Animator animator;
    private SpriteBatch batch;
    int x,y;
    public Crystal(SpriteBatch batch) {
        this.batch=batch;
        this.x=100;
        this.y=200;
    }

    public void create() {
        // TODO: initialize the crystal.
        animator=new Animator(batch,"crystal.png",4,1);
        animator.create();
    }

    public void update(float delta) {
        // TODO: update the crystal.
    }

    public void render() {
        animator.render(x, y);
    }
}
