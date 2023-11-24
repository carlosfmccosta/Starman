package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;

import java.util.Objects;

public class Monster extends Element{
    private int hp;
    private int damage;

    public Monster(int x, int y, int hp, int damage) {
        super(x, y);
        this.hp = hp;
        this.damage = damage;
    }

    public Monster(Position position, int hp, int damage) {
        super(position);
        this.hp = hp;
        this.damage = damage;
    }

    public int getHp() {
        return hp;
    }

    public int getDamage() {
        return damage;
    }

    public void hit() {
        hp--;
    }

    public boolean dead() {
        return (hp <= 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Monster monster = (Monster) o;
        return Objects.equals(getPosition(), monster.getPosition()) && Objects.equals(getDamage(), monster.getDamage()) && Objects.equals(getHp(), monster.getHp());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getPosition(), hp, damage);
    }
}
