package com.aor.starman.model;

import com.aor.starman.model.game.elements.Bullet;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class BulletTest {
    //atualizado
    @Property
    public void move(@ForAll int x, @ForAll int y, @ForAll int dx, @ForAll int dy) {
        Bullet bullet = new Bullet(x, y, dx, dy);
        bullet.move();

        Position expected = new Position(x + dx, y + dy);

        assertEquals(expected, bullet.getPosition());
    }

    @Test
    public void testEqualsAndHashCode() {
        Bullet bullet1 = new Bullet(3, 3, 1, 1);
        Bullet bullet2 = new Bullet(new Position(3, 3), 1, 1);
        Bullet bullet3 = new Bullet(3, 3, 2, 2);

        assertEquals(bullet1, bullet2);
        assertEquals(bullet1.hashCode(), bullet2.hashCode());

        assertNotEquals(bullet1, bullet3);
        assertNotEquals(bullet1.hashCode(), bullet3.hashCode());

        assertNotEquals(bullet2, bullet3);
        assertNotEquals(bullet2.hashCode(), bullet3.hashCode());
    }
}
