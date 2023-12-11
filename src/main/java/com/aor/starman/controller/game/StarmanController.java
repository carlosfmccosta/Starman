package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;

public class StarmanController extends GameController {
    public StarmanController(Arena arena) {
        super(arena);
    }

    public void moveStarmanLeft() {
        moveStarman(getModel().getStarman().getPosition().getLeft());
    }

    public void moveStarmanRight() {
        moveStarman(getModel().getStarman().getPosition().getRight());
    }

    public void moveStarmanUp() {
        moveStarman(getModel().getStarman().getPosition().getUp());
    }

    public void moveStarmanDown() {
        moveStarman(getModel().getStarman().getPosition().getDown());
    }


    private void moveStarman(Position position) {
        if (getModel().isValidStarmanMove(position)) {
            getModel().getStarman().setPosition(position);
            getModel().collideStarmanHeart();
            getModel().collideStarmanMonster();
            getModel().collideStarmanStar();
        }
    }


    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (action == GUI.ACTION.UP) moveStarmanUp();
        if (action == GUI.ACTION.RIGHT) moveStarmanRight();
        if (action == GUI.ACTION.DOWN) moveStarmanDown();
        if (action == GUI.ACTION.LEFT) moveStarmanLeft();
    }
}
