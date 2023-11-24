package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Element element = (Element) o;
        return Objects.equals(position, element.position);
    }

    @Override
    public int hashCode() {
        return Objects.hash(position);
    }
}
