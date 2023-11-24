package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

import java.util.Objects;

public class Starman extends Element{

    private int hp;

    public Starman(int x, int y) {
        super(x, y);
        hp = 10;
    }

    public Starman(Position position) {
        super(position);
        hp = 10;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void hit(int damage) {
        hp -= damage;
    }

    public void hpUp() {
        hp++;
    }

    public int getHP() {
    return hp;
    }

    public boolean dead() {
        return (hp <= 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Starman starman = (Starman) o;
        return Objects.equals(getPosition(), starman.getPosition()) && Objects.equals(hp, starman.getHP());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getPosition(), hp);
    }
}
