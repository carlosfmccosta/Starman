package com.aor.starman.controller;

import com.aor.starman.Game;
import com.aor.starman.controller.game.StarController;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Guardian;
import com.aor.starman.model.game.elements.Star;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class StarControllerTest {
    private StarController starController;
    private Arena arenaMock;

    @BeforeEach
    void setup() {
        arenaMock = mock(Arena.class);
        starController = new StarController(arenaMock);
    }

    @Test
    void testStarSpawn() throws IOException {
        Game game = mock(Game.class);
        GUI.ACTION action = GUI.ACTION.UP;
        long time = 10000; // Assuming the time when the star should spawn

        when(arenaMock.getWidth()).thenReturn(10);
        when(arenaMock.getHeight()).thenReturn(10);
        when(arenaMock.getStar()).thenReturn(null);
        when(arenaMock.isValidStarAndHeartSpawn(any())).thenReturn(true);

        starController.step(game, action, time);

        verify(arenaMock).setStar(any(Star.class));
        verify(arenaMock, times(4)).spawnMonster(any(Guardian.class));
    }

    @Test
    void testRandomStarPosition() {
        when(arenaMock.getWidth()).thenReturn(10);
        when(arenaMock.getHeight()).thenReturn(10);
        when(arenaMock.isValidStarAndHeartSpawn(any())).thenReturn(true);

        Position position = starController.randomStarPosition();

        // Assert that the returned position is within the bounds of the arena
        assertEquals(true, position.getX() >= 0 && position.getX() < 10);
        assertEquals(true, position.getY() >= 0 && position.getY() < 10);
    }
}
