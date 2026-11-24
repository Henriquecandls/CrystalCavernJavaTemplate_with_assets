package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

/** TODO: design and implement a cave creature. */
public class Creature {
    private Animator animator;
    private SpriteBatch batch;
    private int x,y;

    public Creature(SpriteBatch batch) {
        this.batch=batch;
        this.x=100;
        this.y=200;
    }

    public void create() {
        // TODO: initialize the creature.

        animator=new Animator(batch,"creature.png",4,1);
        animator.create();
    }

    public void update(float delta) {
        // TODO: update the creature.

    }

    public void render() {

        animator.render(x, y);
        // y-=5;
    }
}
