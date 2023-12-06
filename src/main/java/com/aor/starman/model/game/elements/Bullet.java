package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Bullet extends Element{
    private int dx, dy;
    public Bullet(int x, int y, int dx, int dy) {
        super(x, y);
        this.dx = dx;
        this.dy = dy;
    }
    public Bullet(Position position) {super(position);}

    public void move() {
        setPosition(new Position(getPosition().getX() + dx, getPosition().getY() + dy ));
    }
}
