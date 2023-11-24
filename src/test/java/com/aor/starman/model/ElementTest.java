package com.aor.starman.model;

import com.aor.starman.model.game.elements.Element;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ElementTest {

    @Property
    public void getPosition(@ForAll int x, @ForAll int y) {

        Element element = new Element(x, y);
        Position position = element.getPosition();

        assertEquals(x, position.getX());
        assertEquals(y, position.getY());
    }

    @Property
    void setPositionUpdatesPosition(@ForAll int x, @ForAll int y, @ForAll int newX, @ForAll int newY) {
        Element element = new Element(x, y);
        Position newPosition = new Position(newX, newY);

        element.setPosition(newPosition);
        Position currentPosition = element.getPosition();

        assertEquals(newX, currentPosition.getX());
        assertEquals(newY, currentPosition.getY());
    }

    @Property
    void Equals(@ForAll int x, @ForAll int y) {
        Element e1 = new Element(x, y);
        Element e2 = new Element(x, y);
        assertTrue(e1.equals(e2));
    }

    @Test
    void notEquals() {
        Element e1 = new Element(0,0);
        Element e2 = new Element(1,1);
        assertFalse(e1.equals(e2));
    }
}
