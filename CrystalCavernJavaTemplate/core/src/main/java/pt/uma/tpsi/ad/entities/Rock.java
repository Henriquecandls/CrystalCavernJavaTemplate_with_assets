package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 *
 */
public class Rock extends FallingItem {

      //xy fall
    public Rock(SpriteBatch batch) {
        this(batch, 250, 350, 220f);
    }


     // Cria

    public Rock(SpriteBatch batch, float x, float y) {
        this(batch, x, y, 220f);
    }

    /**
     * itemman
     */
    public Rock(SpriteBatch batch, float x, float y, float fallingSpeed) {
        super(batch, x, y, fallingSpeed);
    }

    /**
     * Carrega a imagem de animação da pedra.
     */
    @Override
    public void create() {
        createAnimator("rock.png");
    }

}
