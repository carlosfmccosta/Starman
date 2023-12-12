package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Heart;

import java.io.IOException;
import java.util.Random;

public class HeartController extends GameController{

    private long lastSpawn;

    public HeartController(Arena arena) {
        super(arena);
        this.lastSpawn = 0;
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (time - lastSpawn > 10000) {
            Position position = randomHeartPosition();
            getModel().spawnHeart(new Heart(position));

            this.lastSpawn = time;
        }
    }

    public Position randomHeartPosition() {
        Random random = new Random();

        int x = random.nextInt(getModel().getWidth());
        int y = random.nextInt(getModel().getHeight());

        Position position = new Position(x, y);

        if (getModel().isValidStarAndHeartSpawn(position)) return position;
        else return randomHeartPosition();
    }
}
