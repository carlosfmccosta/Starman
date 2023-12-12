package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Hunter;
import com.aor.starman.model.game.elements.Monster;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class MonsterController extends GameController {
    private long lastMovement;
    private long lastSpawn;

    public MonsterController(Arena arena) {
        super(arena);
        this.lastSpawn = 0;
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastSpawn > 7500){
            Position position = randomHunterPosition();
            getModel().spawnMonster(new Hunter(position));
            lastSpawn = time;
        }
        if (time - lastMovement > 500) {
            Iterator<Monster> monsterIterator = getModel().getMonsters().iterator();
            List<Monster> monstersToRemove = new ArrayList<>();
            while (monsterIterator.hasNext()) {
                Monster monster = monsterIterator.next();
                monster.move(getModel());

                if (getModel().getStarman().getPosition().equals(monster.getPosition())) {
                    getModel().getStarman().hit(monster.getDamage());
                }

                Iterator<Bullet> bulletIterator = getModel().getBullets().iterator();
                while (bulletIterator.hasNext()) {
                    Bullet bullet = bulletIterator.next();
                    if (!monstersToRemove.contains(monster) && bullet.getPosition().equals(monster.getPosition())) {
                        monster.hit();
                        if (monster.dead()) monstersToRemove.add(monster);
                        bulletIterator.remove();
                    }
                }
            }
            getModel().getMonsters().removeAll(monstersToRemove);
            this.lastMovement = time;
        }
    }


    public Position randomHunterPosition() {
        Random random = new Random();

        int x = random.nextInt(getModel().getWidth());
        int y = random.nextInt(getModel().getHeight());

        Position position = new Position(x, y);

        if (getModel().isValidMonsterMove(position)) return position;
        else return randomHunterPosition();
    }

}

