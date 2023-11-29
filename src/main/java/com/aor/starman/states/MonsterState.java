package com.aor.starman.states;

import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;

public interface MonsterState {
    void move(Monster monster, Starman starman);
}
