package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Bullet extends Element{
    public Bullet(int x, int y) {
        super(x, y);
    }
    public Bullet(Position position) {super(position);}
}
