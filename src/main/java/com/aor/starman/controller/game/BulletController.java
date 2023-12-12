package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Wall;

import java.io.IOException;
import java.util.Iterator;

public class BulletController extends GameController{
    private long lastMovement;

    public BulletController(Arena arena) {
        super(arena);

        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        shoot(action);
        if (time - lastMovement > 250) {
            Iterator<Bullet> bulletIterator = getModel().getBullets().iterator();
            while (bulletIterator.hasNext()) {
                Bullet bullet = bulletIterator.next();
                bullet.move();

                Iterator<Monster> monsterIterator = getModel().getMonsters().iterator();
                while (monsterIterator.hasNext()) {
                    Monster monster = monsterIterator.next();
                    if (monster.getPosition().equals(bullet.getPosition())) {
                        monster.hit();
                        if (monster.dead()) monsterIterator.remove();
                        bulletIterator.remove();
                        break;
                    }
                }

                for (Wall wall : getModel().getWalls()) {
                    if (wall.getPosition().equals(bullet.getPosition())){
                        bulletIterator.remove();
                        break;
                    }
                }
            }

            this.lastMovement = time;
        }
    }



    public void shoot(GUI.ACTION action) {
        if (action == GUI.ACTION.W) getModel().spawnBullet(new Bullet(getModel().getStarman().getPosition(), 0, -1));
        if (action == GUI.ACTION.D) getModel().spawnBullet(new Bullet(getModel().getStarman().getPosition(), 1, 0));
        if (action == GUI.ACTION.S) getModel().spawnBullet(new Bullet(getModel().getStarman().getPosition(), 0, 1));
        if (action == GUI.ACTION.A) getModel().spawnBullet(new Bullet(getModel().getStarman().getPosition(), -1, 0));
    }
}
