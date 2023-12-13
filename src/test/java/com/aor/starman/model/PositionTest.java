package com.aor.starman.model;

import static org.junit.jupiter.api.Assertions.*;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Test;

public class PositionTest {
    //atualizado
    private Position position;

    @Property
    void getLeft(@ForAll int x, @ForAll int y) {
        assertEquals(x - 1, new Position(x, y).getLeft().getX());
        assertEquals(y, new Position(x, y).getLeft().getY());
    }

    @Property
    void getRight(@ForAll int x, @ForAll int y) {
        assertEquals(x + 1, new Position(x, y).getRight().getX());
        assertEquals(y, new Position(x, y).getRight().getY());
    }

    @Property
    void getUp(@ForAll int x, @ForAll int y) {
        assertEquals(x, new Position(x, y).getUp().getX());
        assertEquals(y - 1, new Position(x, y).getUp().getY());
    }

    @Property
    void getDown(@ForAll int x, @ForAll int y) {
        assertEquals(x, new Position(x, y).getDown().getX());
        assertEquals(y + 1, new Position(x, y).getDown().getY());
    }

    @Test
    public void testDistance() {
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(3, 4);

        int expectedDistance = 5;
        assertEquals(expectedDistance, pos1.distance(pos2));
    }

    @Test
    public void testDistanceX() {
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(3, 1);

        int expectedDistanceX = 3;
        assertEquals(expectedDistanceX, pos1.distanceX(pos2));
    }

    @Test
    public void testDistanceY() {
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(1, 5);

        int expectedDistanceY = 5;
        assertEquals(expectedDistanceY, pos1.distanceY(pos2));
    }

    @Test
    public void testEquals() {
        Position pos1 = new Position(2, 3);
        Position pos2 = new Position(2, 3);
        Position pos3 = new Position(5, 7);

        assertEquals(pos1, pos2);
        assertNotEquals(pos1, pos3);
    }
}


