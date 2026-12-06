package pt.uma.tpsi.ad.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import pt.uma.tpsi.ad.entities.*;


public class Game extends ApplicationAdapter {
    private SpriteBatch batch;
    private BackgroundManagement backgroundManagement;
    private BitmapFont font;
    private Player player;
    private ItemManager itemManager;

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
            Gdx.files.internal("gamefont.png"), false);
        player = new Player(batch);
        player.create();
        itemManager = new ItemManager(batch);
        itemManager.setPlayer(player);
        itemManager.create();
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        player.update(delta);
        itemManager.update(delta);
        batch.begin();
        backgroundManagement.render(batch);
        font.draw(batch, "Crystal Cavern", 20, 700);
        player.render();
        itemManager.render();
        batch.end();
    }

    @Override
    public void dispose() {
        itemManager.dispose();
        player.dispose();
        backgroundManagement.dispose();
        font.dispose();
        batch.dispose();
    }
}
