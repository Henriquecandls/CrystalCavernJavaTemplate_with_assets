package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.Creature;
import pt.uma.tpsi.ad.entities.Crystal;
import pt.uma.tpsi.ad.entities.Player;
import pt.uma.tpsi.ad.entities.Creature;

public class Game extends ApplicationAdapter {
    private SpriteBatch batch;
    private BackgroundManagement backgroundManagement;
    private BitmapFont font;
    private Player player;
    private Creature creature;
    private Crystal crystal;

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
            Gdx.files.internal("gamefont.png"), false);
        player=new Player(batch);
        player.create();
        creature=new Creature(batch);
        creature.create();
    }

    @Override
    public void render() {
        batch.begin();
        backgroundManagement.render(batch);
        font.draw(batch, "Crystal Cavern", 20, 700);
        player.render();
        creature.render();
        batch.end();
    }

    @Override
    public void dispose() {
        backgroundManagement.dispose();
        font.dispose();
        batch.dispose();
    }
}
