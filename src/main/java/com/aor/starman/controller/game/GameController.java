package com.aor.starman.controller.game;

import com.aor.starman.controller.Controller;
import com.aor.starman.model.game.arena.Arena;

public abstract class GameController extends Controller<Arena> {
    public GameController(Arena arena) {
        super(arena);
    }
}
