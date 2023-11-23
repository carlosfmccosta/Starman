package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Guardian extends Monster{
    public Guardian (int x, int y) {
        super(x, y, 2, 1);
    }
    public Guardian (Position position) {super(position, 2, 1);}
}
