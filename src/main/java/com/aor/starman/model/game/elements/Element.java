package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

public class Element {

    private Position position;

    public Element(int x, int y) {
        position = new Position(x, y);
    }

    public Element(Position position) {this.position = position; }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
}
