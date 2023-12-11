package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.arena.Arena;

public class StarmanController extends GameController {
    public StarmanController(Arena arena) {
        super(arena);
    }

    public void moveStarmanLeft() {
        getModel().StarmanMoveLeft();
    }

    public void moveStarmanRight() {
        getModel().StarmanMoveRight();
    }

    public void moveStarmanUp() {
        getModel().StarmanMoveUp();
    }

    public void moveStarmanDown() {
        getModel().StarmanMoveDown();
    }


    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (action == GUI.ACTION.UP) moveStarmanUp();
        if (action == GUI.ACTION.RIGHT) moveStarmanRight();
        if (action == GUI.ACTION.DOWN) moveStarmanDown();
        if (action == GUI.ACTION.LEFT) moveStarmanLeft();
    }
}
