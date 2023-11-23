package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Hunter extends Monster{
    public Hunter(int x, int y) {
        super(x, y, 1, 2);
    }
    public Hunter(Position position) {super(position, 1, 2);}
}
