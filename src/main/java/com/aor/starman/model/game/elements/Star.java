package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Star extends Element{
    public Star(int x, int y) {
        super (x, y);
    }
    public Star(Position position) {super(position);}
}
