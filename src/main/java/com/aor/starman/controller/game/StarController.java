package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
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
            getModel().spawnStar(new Star(position));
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
