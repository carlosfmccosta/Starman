package com.aor.starman.states;

import com.aor.starman.controller.Controller;
import com.aor.starman.controller.game.ArenaController;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.viewer.Viewer;
import com.aor.starman.viewer.game.GameViewer;

public class GameState extends State<Arena> {
    public GameState(Arena arena) {
        super(arena);
    }

    @Override
    protected Viewer<Arena> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Arena> getController() {
        return new ArenaController(getModel());
    }
}