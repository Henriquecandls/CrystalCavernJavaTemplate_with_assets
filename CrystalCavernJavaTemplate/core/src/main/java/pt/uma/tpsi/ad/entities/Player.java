package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.game.Animator;

public class Player {

    private Animator animator;
    private SpriteBatch batch;

    private int x,y;

    public Player(SpriteBatch batch) {
        this.batch=batch;
        this.x=100;
        this.y=10;
    }

    public void create() {
        animator=new Animator(batch,"player.png",4,1);
        animator.create();
    }

    public void update(float delta) {

    }

    public void render() {
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT))
            x+=5;
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT))
            x-=5;
        animator.render(x, y);
    }
}
