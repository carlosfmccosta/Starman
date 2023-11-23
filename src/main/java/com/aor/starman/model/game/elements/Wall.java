package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Wall extends Element{
    public Wall (int x, int y) {
        super (x, y);
    }
    public Wall (Position position) {super(position);}
}
