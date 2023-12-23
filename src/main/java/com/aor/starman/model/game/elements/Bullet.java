package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

import java.util.Objects;

public class Bullet extends Element{
    private int dx, dy;
    public Bullet(int x, int y, int dx, int dy) {
        super(x, y);
        this.dx = dx;
        this.dy = dy;
    }
    public Bullet(Position position, int dx, int dy) {
        super(position);
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public void setDx(int dx) {
        this.dx = dx;
    }

    public int getDy() {
        return dy;
    }

    public void setDy(int dy) {
        this.dy = dy;
    }

    public void move() {
        setPosition(new Position(getPosition().getX() + dx, getPosition().getY() + dy ));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bullet)) return false;
        Bullet bullet = (Bullet) o;
        return dx == bullet.dx &&
                dy == bullet.dy &&
                Objects.equals(getPosition(), bullet.getPosition());
    }

    // Override hashCode method to generate a hash for Bullet objects
    @Override
    public int hashCode() {
        return Objects.hash(dx, dy, getPosition());
    }
}
