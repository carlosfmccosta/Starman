package com.aor.starman.model.game.arena;

import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;
import com.aor.starman.model.game.elements.Wall;

import java.util.List;

public abstract class ArenaBuilder {

    //Only Starman, some Hunters and the walls will be built by the builder
    //Stars, Guardians, Hearts and more Hunters will be spawned along the game, in places that are not predetermined

    public Arena createArena() {
        Arena arena = new Arena(getWidth(), getHeight());

        arena.setStarman(createStarman());
        arena.setMonsters(createMonsters());
        arena.setWalls(createWalls());

        return arena;
    }

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Wall> createWalls();

    protected abstract List<Monster> createHunters();

    protected abstract Starman createStarman();
}
