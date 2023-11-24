package com.aor.starman.model;


import com.aor.starman.model.game.elements.Element;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Guardian;
import com.aor.starman.model.game.elements.Hunter;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MonsterTest {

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


}




