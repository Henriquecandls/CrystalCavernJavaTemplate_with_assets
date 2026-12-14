
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/**
 *  .
 */
public class ItemManager {


    private SpriteBatch batch;
    private List<FallingItem> items;
    private List<Tool> tools;
    private Random random = new Random();
    private Player player;
    private Timer spawnTimer;
    private volatile boolean disposed;
    private boolean active = true;
    private int score;
    private int crystalsCollected;
    private int lives = 3;

     //start

    public ItemManager(SpriteBatch batch) {
        this.batch = batch;
        this.items = new ArrayList<>();
        this.tools = new ArrayList<>();
    }

    //temporizadorrandomitem
    public void create() {
        disposed = false;
        spawnTimer = new Timer("crystal-cavern-item-spawner", true);
        spawnTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                Gdx.app.postRunnable(() -> {
                    if (!disposed) {
                        if (!active) {
                            return;
                        }
                        FallingItem item = createRandomItem();
                        item.create();
                        items.add(item);
                        items.sort(Comparator.comparingInt(AnimatedSprite::getPoints));
                    }
                });
            }
        }, 2000L, 2000L); //2
    }

    /**
     * up itens, ferramentas e colisões
     */
    public void update(float delta) {
        if (!active) {
            return;
        }

        Iterator<FallingItem> iterator = items.iterator();
        //list
        while (iterator.hasNext()) {

            FallingItem item = iterator.next();
            item.update(delta);

            if (item.getBoundingBox().y + item.getBoundingBox().height < 0) {

                item.dispose();
                iterator.remove();

            } else if (player != null && item.collidedWith(player)) {

                if (item instanceof Crystal) {
                    crystalsCollected++;
                    score += item.getPoints();
                } else {
                    lives = Math.max(0, lives - 1);
                }
                item.setCollision(true);
                item.dispose();
                iterator.remove();
            }
        }
 //list tool
        Iterator<Tool> toolIterator = tools.iterator();
        while (toolIterator.hasNext()) {
            Tool tool = toolIterator.next();
            tool.update(delta);

            if (tool.isOutsideScreen(Gdx.graphics.getHeight())) {
                tool.dispose();
                toolIterator.remove();
                continue;
            }

            Iterator<FallingItem> itemIterator = items.iterator();
            while (itemIterator.hasNext()) {
                FallingItem item = itemIterator.next();
                if (item instanceof Creature && tool.collidedWith(item)) {
                    score += item.getPoints();
                    item.dispose();
                    itemIterator.remove();
                    tool.dispose();
                    toolIterator.remove();
                    break;
                }
            }
        }
    }

    /**
     * random
     */
    private FallingItem createRandomItem() {
        int maxX = Math.max(1, Gdx.graphics.getWidth() - 116);
        float x = random.nextInt(maxX);
        float speed = 120f + random.nextFloat() * 180f;
        float y = Gdx.graphics.getHeight() - 116;

        switch (random.nextInt(3)) {
            case 0:
                return new Crystal(batch, x, y, speed);
            case 1:
                return new Creature(batch, x, y, speed);
            default:
                return new Rock(batch, x, y, speed);
        }
    }


    public void launchTool() {
        if (active && player != null) {
            Tool tool = new Tool(batch,
                player.getBoundingBox().x + player.getBoundingBox().width / 2f - 32f,
                player.getBoundingBox().y + player.getBoundingBox().height);
            tool.create();
            tools.add(tool);
        }
    }


    public void setPlayer(Player player) {
        this.player = player;
    }


     //Ativa ou pausa up itens e ferramentas.

    public void setActive(boolean active) {
        this.active = active;
    }


    public void reset() {
        clearItems();
        score = 0;
        crystalsCollected = 0;
        lives = 3;
        active = true;
    }


    public int getScore() {
        return score;
    }


    public int getCrystalsCollected() {
        return crystalsCollected;
    }


    public int getLives() {
        return lives;
    }


    public void render() {
        for (FallingItem item : items) {
            item.render();
        }
        for (Tool tool : tools) {
            tool.render();
        }
    }


    public void dispose() {
        disposed = true;
        if (spawnTimer != null) {
            spawnTimer.cancel();
        }
        clearItems();
    }

    /
    private void clearItems() {
        for (AnimatedSprite item : items) {
            item.dispose();
        }
        items.clear();
        for (Tool tool : tools) {
            tool.dispose();
        }
        tools.clear();
    }
}
