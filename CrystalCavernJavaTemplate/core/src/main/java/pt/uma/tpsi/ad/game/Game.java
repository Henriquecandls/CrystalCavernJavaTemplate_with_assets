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
    private HUD hud;
    private Player player;
    private Tool heldTool;
    private ItemManager itemManager;
    private boolean gameOver;
    private boolean victory;


    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        batch = new SpriteBatch();
        backgroundManagement = new BackgroundManagement(batch);
        font = new BitmapFont(Gdx.files.internal("gamefont.fnt"),
            Gdx.files.internal("gamefont.png"), false);
        hud = new HUD(font);
        player = new Player(batch);
        player.create();
        heldTool = new Tool(batch, 0, 0);
        heldTool.create();
        itemManager = new ItemManager(batch);
        itemManager.setPlayer(player);
        itemManager.create();
    }

    /**
     *  render o fundo, jogador, ferramentas, itens e HUD.
     */
    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        if (gameOver && Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.R)) {
            startNewRound();
        }

        if (!gameOver) {
            player.update(delta);
            if (player.launchToolRequested()) {
                itemManager.launchTool();
            }
            itemManager.update(delta);
            if (itemManager.getCrystalsCollected() >= 10 || itemManager.getLives() <= 0) {
                victory = itemManager.getCrystalsCollected() >= 10;
                gameOver = true;
                itemManager.setActive(false);
            }
        }

        batch.begin();
        backgroundManagement.render(batch);
        player.render();
        heldTool.setPosition(
            player.getBoundingBox().x + player.getBoundingBox().width * 0.6f,
            player.getBoundingBox().y + player.getBoundingBox().height * 0.25f);
        heldTool.render();
        itemManager.render();
        hud.render(batch, itemManager.getLives(), itemManager.getScore(),
            itemManager.getCrystalsCollected());
        if (gameOver) {
            String message = victory ? "VITORIA! Carrega R para nova ronda"
                : "DERROTA! Carrega R para nova ronda";
            font.draw(batch, message, Gdx.graphics.getWidth() / 2f - 180,
                Gdx.graphics.getHeight() / 2f);
        }
        batch.end();
    }

    /**
     * Recomeça a ronda, limpando itens e restaurando o estado inicial.
     */
    private void startNewRound() {
        itemManager.reset();
        player.reset();
        gameOver = false;
        victory = false;
    }

    /**
     * Liberta todos os recursos gráficos e os objetos criados pelo jogo.
     */
    @Override
    public void dispose() {
        itemManager.dispose();
        heldTool.dispose();
        player.dispose();
        backgroundManagement.dispose();
        font.dispose();
        batch.dispose();
    }
}
