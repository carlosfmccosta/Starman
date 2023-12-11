package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Monster;

import java.io.IOException;
import java.util.Iterator;

public class MonsterController extends GameController {
    private long lastMovement;

    public MonsterController(Arena arena) {
        super(arena);

        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            Iterator<Monster> monsterIterator = getModel().getMonsters().iterator();
            while (monsterIterator.hasNext()) {
                Monster monster = monsterIterator.next();
                monster.move(getModel());

                if (getModel().getStarman().getPosition().equals(monster.getPosition())) {
                    getModel().getStarman().hit(monster.getDamage());
                }

                Iterator<Bullet> bulletIterator = getModel().getBullets().iterator();
                while (bulletIterator.hasNext()) {
                    Bullet bullet = bulletIterator.next();
                    if (bullet.getPosition().equals(monster.getPosition())) {
                        monster.hit();
                        if (monster.dead()) monsterIterator.remove();
                        bulletIterator.remove();
                    }
                }
            }

            this.lastMovement = time;
        }
    }

}

