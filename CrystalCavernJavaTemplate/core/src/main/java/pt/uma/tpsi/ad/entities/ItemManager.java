
package pt.uma.tpsi.ad.entities;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

/** Manages and creates game items. */
public class ItemManager {

    private final SpriteBatch batch;
    private final List<AnimatedSprite> items;
    private final Random random = new Random();
    private Player player;
    private Timer spawnTimer;
    private volatile boolean disposed;

    public ItemManager(SpriteBatch batch) {
        this.batch = batch;
        this.items = new ArrayList<>();
    }

    public void create() {
        disposed = false;
        spawnTimer = new Timer("crystal-cavern-item-spawner", true);
        spawnTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                Gdx.app.postRunnable(() -> {
                    if (!disposed) {
                        AnimatedSprite item = createRandomItem();
                        item.create();
                        items.add(item);
                    }
                });
            }
        }, 2000L, 2000L);
    }

    public void update(float delta) {
        Iterator<AnimatedSprite> iterator = items.iterator();
        while (iterator.hasNext()) {
            AnimatedSprite item = iterator.next();
            item.update(delta);
            if ((player != null && item.collided(player))
                || item.getBoundingBox().y + item.getBoundingBox().height < 0) {
                item.setCollision(true);
                item.dispose();
                iterator.remove();
            }
        }
    }

    private AnimatedSprite createRandomItem() {
        int maxX = Math.max(1, Gdx.graphics.getWidth() - 64);
        float x = random.nextInt(maxX);
        float y = Gdx.graphics.getHeight();

        switch (random.nextInt(3)) {
            case 0:
                return new Crystal(batch, x, y);
            case 1:
                return new Creature(batch, x, y);
            default:
                return new Rock(batch, x, y);
        }
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void render() {
        for (AnimatedSprite item : items) {
            item.render();
        }
    }

    public void dispose() {
        disposed = true;
        if (spawnTimer != null) {
            spawnTimer.cancel();
        }
        for (AnimatedSprite item : items) {
            item.dispose();
        }
        items.clear();
    }
}
