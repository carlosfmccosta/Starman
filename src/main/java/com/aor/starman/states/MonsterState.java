package com.aor.starman.states;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;

public interface MonsterState {
    void move(Monster monster, Arena arena);
}
