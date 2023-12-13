package com.aor.starman.model;


import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.*;
import com.aor.starman.states.ApproachStarState;
import com.aor.starman.states.FollowStarmanState;
import com.aor.starman.states.GuardStarState;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MonsterTest {
    //atualizado

    @Property
    void monsterInitialization(@ForAll int x, @ForAll int y, @ForAll int hp, @ForAll int damage) {
        Monster monster = new Monster(x, y, hp, damage);

        assertEquals(x, monster.getPosition().getX());
        assertEquals(y, monster.getPosition().getY());
        assertEquals(hp, monster.getHp());
        assertEquals(damage, monster.getDamage());
    }

    @Property
    void monsterHit(@ForAll int initialHp, @ForAll int damage) {
        Monster monster = new Monster(0, 0, initialHp, damage);

        monster.hit();

        assertEquals(initialHp-1, monster.getHp());
    }

    @Property
    void monsterDead(@ForAll int initialHp, @ForAll int damage) {

        Monster monster = new Monster(0, 0, initialHp, damage);

        while (monster.getHp() > 0) {
            monster.hit();
        }

        assertTrue(monster.dead());
    }

    @Property
    void monsterNotDead(@ForAll @IntRange(min = 1, max = Integer.MAX_VALUE) int hp, @ForAll int damage) {
        Monster monster = new Monster(0, 0, hp, damage);

        assertFalse(monster.dead());
    }


    @Property
    void guardianInitialHPAndDamage (@ForAll int x, @ForAll int y) {
        Guardian guardian = new Guardian(x, y);
        assertEquals(2, guardian.getHp());
        assertEquals(1, guardian.getDamage());
    }

    @Property
    void hunterInitialHPAndDamage (@ForAll int x, @ForAll int y) {
        Hunter hunter = new Hunter(x, y);
        assertEquals(1, hunter.getHp());
        assertEquals(2, hunter.getDamage());
    }

    @Property
    void Equals(@ForAll int x, @ForAll int y, @ForAll int hp, @ForAll int damage) {
        Monster m1 = new Monster(x, y, hp, damage);
        Monster m2 = new Monster(x, y, hp, damage);
        assertTrue(m1.equals(m2));
    }

    @Test
    public void testNotEqual() {
        // Creating two Monster objects with different attributes
        Monster monster1 = new Monster(1, 1, 10, 100);
        Monster monster2 = new Monster(2, 2, 5, 80);

        // Asserting that the objects are not equal
        assertFalse(monster1.equals(monster2));
    }


    @Test
    public void hunterShouldFollowStarmanAlways_state() {

        Hunter hunter = new Hunter(0, 0);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(10, 0)));
        arena.setStar(new Star (new Position(0, 2)));

        hunter.updateState(arena);

        assertEquals(FollowStarmanState.class, hunter.getState().getClass());
    }

    @Test
    public void guardianShouldFollowStarmanWhenNear_state() {

        Guardian guardian = new Guardian(10, 10);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(13, 10)));
        arena.setStar(new Star (new Position(8, 10)));

        guardian.updateState(arena);

        assertEquals(FollowStarmanState.class, guardian.getState().getClass());
    }

    @Test
    public void guardianShouldGuardStarWhenNear_state() {
        Guardian guardian = new Guardian(10, 10);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(14, 10)));
        arena.setStar(new Star(new Position(12, 10 )));

        guardian.updateState(arena);

        assertEquals(GuardStarState.class, guardian.getState().getClass());
    }

    @Test
    public void guardianShouldApproachStarWhenNotNearStarOrStarman_state() {
        Guardian guardian = new Guardian(10, 10);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(20, 10)));
        arena.setStar(new Star(new Position(0, 10 )));

        guardian.updateState(arena);

        assertEquals(ApproachStarState.class, guardian.getState().getClass());
    }

    @Test
    public void hunterShouldFollowStarmanAlways_move() {

        Hunter hunter = new Hunter(0, 0);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(10, 0)));
        arena.setStar(new Star (new Position(0, 2)));

        hunter.move(arena);

        assertEquals(new Position(1, 0), hunter.getPosition());
    }

    @Test
    public void guardianShouldFollowStarmanWhenNear_move() {

        Guardian guardian = new Guardian(10, 10);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(13, 10)));
        arena.setStar(new Star (new Position(8, 10)));

        guardian.move(arena);

        assertEquals(new Position(11, 10), guardian.getPosition());
    }

    @Test
    public void guardianShouldGuardStarWhenNear_move() {
        Guardian guardian = new Guardian(10, 10);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(14, 10)));
        arena.setStar(new Star(new Position(12, 10 )));

        guardian.move(arena);

        assertTrue(arena.getStar().getPosition().distance(guardian.getPosition()) <= 3);
    }

    @Test
    public void guardianShouldApproachStarWhenNotNearStarOrStarman_move() {
        Guardian guardian = new Guardian(10, 10);

        Arena arena = new Arena(20, 20);
        arena.setStarman(new Starman(new Position(20, 10)));
        arena.setStar(new Star(new Position(0, 10 )));

        guardian.move(arena);

        assertEquals(new Position(9, 10), guardian.getPosition());
    }
}




