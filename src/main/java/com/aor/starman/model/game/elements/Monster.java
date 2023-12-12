package com.aor.starman.model.game.elements;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.states.ApproachStarState;
import com.aor.starman.states.FollowStarmanState;
import com.aor.starman.states.GuardStarState;
import com.aor.starman.states.MonsterState;

import java.util.Objects;

public class Monster extends Element{
    private int hp;
    private int damage;
    private MonsterState state;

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

    public void move(Arena arena) {
        updateState(arena);
        state.move(this, arena);
    }

    public void setState(MonsterState state) {
        this.state = state;
    }

    public MonsterState getState() {
        return state;
    }

    public void updateState(Arena arena) {
        if (this instanceof Hunter) state = new FollowStarmanState(); //Hunters seguem Starman sempre
        else if (arena.getStarman().getPosition().distance(this.getPosition()) <= 3) state = new FollowStarmanState(); //Guardians seguem Starman quando este está próximo
        else if (arena.getStar().getPosition().distance(this.getPosition()) <= 3) state = new GuardStarState(); //Se não estiverem próximos de Starman, mas sim da estrela, protegem-na
        else state = new ApproachStarState(); //Se não estiverem próximos da estrela ou de Starman, movem-se de modo a se aproximar da estrela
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
