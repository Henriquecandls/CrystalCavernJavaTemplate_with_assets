package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

/**
 * Carrega uma folha de sprites, divide-a em quadros e reproduz a animação.
 */
public class Animator {

    // sprites
    private int FRAME_COLS, FRAME_ROWS;
    private Animation<TextureRegion> walkAnimation;//frame da anim regiao tx dif mv
    private Texture walkSheet;//tds anim
    private SpriteBatch spriteBatch;
    private String path;
    private int width, height;
    private boolean flip;


    float stateTime;


    public Animator(SpriteBatch batch, String path, int columns, int rows) {
        this.spriteBatch = batch;
        this.FRAME_COLS = columns;
        this.FRAME_ROWS = rows;
        this.path = path;
        this.flip = false;
    }


    public void setFlip(boolean flip) {
        this.flip = flip;
    }


    public void create() {


        walkSheet = new Texture(Gdx.files.internal(path));
        // tamanho de cada quadro.
        this.width = walkSheet.getWidth() / FRAME_COLS;
        this.height = walkSheet.getHeight() / FRAME_ROWS;


        TextureRegion[][] tmp = TextureRegion.split(walkSheet,
            walkSheet.getWidth() / FRAME_COLS,
            walkSheet.getHeight() / FRAME_ROWS);


        TextureRegion[] walkFrames = new TextureRegion[FRAME_COLS * FRAME_ROWS];
        int index = 0;
        for (int i = 0; i < FRAME_ROWS; i++) {  //linha
            for (int j = 0; j < FRAME_COLS; j++) {
                walkFrames[index++] = tmp[i][j];
            }
        }

        // tempo animaçao.
        walkAnimation = new Animation<TextureRegion>(0.095f, walkFrames);
        // Reinicia o tempo da animação.
        stateTime = 0f;
    }



    public void render(float posX, float posY) {
        render(posX, posY, width, height);
    }

    /**
     * Desenha o quadro atual no tamanho indicado.
     */
    public void render(float posX, float posY, float renderWidth, float renderHeight) {

        stateTime += Gdx.graphics.getDeltaTime();
        // Obtém o quadro correspondente ao tempo atual e repete a animação.
        TextureRegion currentFrame = walkAnimation.getKeyFrame(stateTime, true);
        float drawX = flip ? posX + renderWidth : posX;
        float drawWidth = flip ? -renderWidth : renderWidth;
        spriteBatch.draw(currentFrame, drawX, posY, drawWidth, renderHeight);
    }

    public void dispose() {
        walkSheet.dispose();
    }


    public int getHeight() {
        return height;
    }


    public int getWidth() {
        return width;
    }
}
