package com.aor.starman.model.game.elements;

public class Monster extends Element{
    private int hp;
    private int damage;

    public Monster(int x, int y, int hp, int damage) {
        super(x, y);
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
}
