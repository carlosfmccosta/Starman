package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Guardian;
import com.aor.starman.model.game.elements.Star;

import java.io.IOException;
import java.util.Random;

public class StarController extends GameController{

    public StarController(Arena arena) {
        super(arena);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (getModel().getStar() == null) {
            Position position = randomStarPosition();
            getModel().setStar(new Star(position));
            getModel().spawnMonster(new Guardian(position.getUp()));
            getModel().spawnMonster(new Guardian(position.getDown()));
            getModel().spawnMonster(new Guardian(position.getLeft()));
            getModel().spawnMonster(new Guardian(position.getRight()));
        }
    }

    public Position randomStarPosition() {
        Random random = new Random();

        int x = random.nextInt(getModel().getWidth());
        int y = random.nextInt(getModel().getHeight());

        Position position = new Position(x, y);

        if (getModel().isValidStarAndHeartSpawn(position)) return position;
        else return randomStarPosition();
    }
}
