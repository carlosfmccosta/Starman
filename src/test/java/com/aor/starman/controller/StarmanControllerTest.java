package com.aor.starman.controller;

import com.aor.starman.controller.game.StarmanController;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Starman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class StarmanControllerTest {
    private StarmanController starmanController;
    private Arena arenaMock;

    @BeforeEach
    void setup() {
        arenaMock = mock(Arena.class);
        starmanController = new StarmanController(arenaMock);

        Starman starmanMock = mock(Starman.class);
        when(arenaMock.getStarman()).thenReturn(starmanMock);
    }

    @Test
    void testMoveStarmanUp() {
        Position currentPosition = new Position(5, 5);
        Position expectedPosition = new Position(5, 4);

        when(arenaMock.getStarman().getPosition()).thenReturn(currentPosition);
        when(arenaMock.isValidStarmanMove(expectedPosition)).thenReturn(true);

        starmanController.moveStarmanUp();

        verify(arenaMock.getStarman()).setPosition(expectedPosition);
    }

    @Test
    void testMoveStarmanDown() {
        Position currentPosition = new Position(5, 5);
        Position expectedPosition = new Position(5, 6);

        when(arenaMock.getStarman().getPosition()).thenReturn(currentPosition);
        when(arenaMock.isValidStarmanMove(expectedPosition)).thenReturn(true);

        starmanController.moveStarmanDown();

        verify(arenaMock.getStarman()).setPosition(expectedPosition);
    }

    @Test
    void testMoveStarmanLeft() {
        Position currentPosition = new Position(5, 5);
        Position expectedPosition = new Position(4, 5);

        when(arenaMock.getStarman().getPosition()).thenReturn(currentPosition);
        when(arenaMock.isValidStarmanMove(expectedPosition)).thenReturn(true);

        starmanController.moveStarmanLeft();

        verify(arenaMock.getStarman()).setPosition(expectedPosition);
    }

    @Test
    void testMoveStarmanRight() {
        Position currentPosition = new Position(5, 5);
        Position expectedPosition = new Position(6, 5);

        when(arenaMock.getStarman().getPosition()).thenReturn(currentPosition);
        when(arenaMock.isValidStarmanMove(expectedPosition)).thenReturn(true);

        starmanController.moveStarmanRight();

        verify(arenaMock.getStarman()).setPosition(expectedPosition);
    }
}
