package com.aor.starman.model;

import com.aor.starman.model.game.elements.Starman;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StarmanTest {
    //atualizado
    @Property
    void initialHP (@ForAll int x, @ForAll int y) {
        Starman starman = new Starman(x, y);
        assertEquals(10, starman.getHP());
    }

    @Property
    void starmangetHP (@ForAll int hp) {
        Starman starman = new Starman(0,0);
        starman.setHp(hp);
        assertEquals(hp, starman.getHP());
    }

    @Property
    void starmanHit (@ForAll int hp, @ForAll int damage) {
        Starman starman = new Starman(0,0);
        starman.setHp(hp);
        starman.hit(damage);
        assertEquals(hp - damage, starman.getHP());
    }

    @Property
    void starmanHpUp (@ForAll int initialHP) {
        Starman starman = new Starman(0,0);
        starman.setHp(initialHP);
        starman.hpUp();
        assertEquals(initialHP+1, starman.getHP());
    }

    @Property
    void starmanDead (@ForAll int hp) {
        Starman starman = new Starman(0, 0);
        starman.setHp(hp);

        while (starman.getHP() > 0) {
            starman.hit(1);
        }

        assertTrue(starman.dead());
    }

    @Property
    void starmanNotDead (@ForAll @IntRange(min = 1, max = Integer.MAX_VALUE) int hp) {
        Starman starman = new Starman(0,0);
        starman.setHp(hp);
        assertFalse(starman.dead());
    }

    @Test
    public void testEqualsSameObject() {
        Starman starman = new Starman(10, 20);
        assertTrue(starman.equals(starman)); // Same object should be equal to itself
    }

    @Test
    public void testEqualsEqualObjects() {
        Starman starman1 = new Starman(10, 20);
        Starman starman2 = new Starman(10, 20);
        assertTrue(starman1.equals(starman2)); // Objects with same attributes should be equal
    }

    @Test
    public void testNotEqual(){
        Starman starman1 = new Starman(10, 20);
        Starman starman2 = new Starman(40, 30);
        assertFalse(starman1.equals(starman2));
    }

    @Test
    public void testNotEqualWhenHpIsDifferent() {
        Starman starman1 = new Starman(10, 20);
        Starman starman2 = new Starman(10, 20);
        starman2.setHp(5);
        assertFalse(starman1.equals(starman2));
    }

}
