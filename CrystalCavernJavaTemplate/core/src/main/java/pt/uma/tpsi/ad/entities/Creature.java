
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;


public class Creature extends FallingItem {


      //x y velo

    public Creature(SpriteBatch batch) {

        this(batch, 100, 200, 200f);
    }


    public Creature(SpriteBatch batch, float x, float y) {

        this(batch, x, y, 200f);
    }


     // itemmanager

    public Creature(SpriteBatch batch, float x, float y, float fallingSpeed) {

        super(batch, x, y, fallingSpeed);
    }


    @Override
    public void create() {

        createAnimator("creature.png");
    }


    @Override
    public int getPoints() {
        return 25;
    }
}
