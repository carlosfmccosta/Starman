package com.aor.starman.controller;

import com.aor.starman.controller.game.HeartController;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Heart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class HeartControllerTest {
    private HeartController heartController;
    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = Mockito.mock(Arena.class);
        heartController = new HeartController(arena);
    }

    @Test
    void testHeartSpawn() throws IOException {
        Heart heartMock = Mockito.mock(Heart.class);
        List<Heart> hearts = new ArrayList<>();
        hearts.add(heartMock);

        when(arena.isValidStarAndHeartSpawn(any(Position.class))).thenReturn(true);
        when(arena.getWidth()).thenReturn(10);
        when(arena.getHeight()).thenReturn(10);
        when(arena.getHearts()).thenReturn(hearts);

        heartController.step(null, null, 10001);

        verify(arena, times(1)).spawnHeart(any(Heart.class));
    }
}
