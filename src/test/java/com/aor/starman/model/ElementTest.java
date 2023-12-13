package com.aor.starman.model;

import com.aor.starman.model.game.elements.Element;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class ElementTest {
//atualizado
    @Test
    public void testGetPosition() {
        Element element = new Element(5, 10);
        Position position = element.getPosition();

        assertEquals(new Position(5, 10), position);
    }

    @Test
    public void testSetPosition() {
        Element element = new Element(5, 10);
        element.setPosition(new Position(3, 7));

        assertEquals(new Position(3, 7), element.getPosition());
    }

    @Test
    public void testEqualsAndHashCode() {
        Element element1 = new Element(5, 10);
        Element element2 = new Element(5, 10);
        Element element3 = new Element(3, 7);

        assertEquals(element1, element2);
        assertEquals(element1.hashCode(), element2.hashCode());

        assertNotEquals(element1, element3);
        assertNotEquals(element1.hashCode(), element3.hashCode());
    }

    @Property
    public void settingPositionIsReflectedInGetPosition(@ForAll int x1, @ForAll int y1, @ForAll int x2, @ForAll int y2) {
        Element element = new Element(x1, y1);
        element.setPosition(new Position(x2, y2));

        Position position = element.getPosition();

        // Verify that getPosition() reflects the last set position
        assertEquals(new Position(x2, y2), position);
    }

    @Property
    public void equalityIsReflexive(@ForAll int x, @ForAll int y) {
        Element element = new Element(x, y);

        // An object should be equal to itself
        assertEquals(element, element);
    }

    @Property
    public void equalElementsHaveSameHashCode(@ForAll int x, @ForAll int y) {
        Element element1 = new Element(x, y);
        Element element2 = new Element(x, y);

        // Equal elements should have the same hash code
        assertEquals(element1.hashCode(), element2.hashCode());
    }

    @Property
    public void settingSamePositionTwiceProducesSameElement(@ForAll int x, @ForAll int y) {
        Element element = new Element(x, y);
        Position position = new Position(x, y);

        element.setPosition(position);
        Element elementAfterFirstSet = new Element(position);

        element.setPosition(position);
        Element elementAfterSecondSet = new Element(position);

        // Setting the same position twice should produce the same element
        assertEquals(elementAfterFirstSet, elementAfterSecondSet);
    }
}
