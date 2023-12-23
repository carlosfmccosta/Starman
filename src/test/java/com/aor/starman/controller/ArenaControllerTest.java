package com.aor.starman.controller;

import com.aor.starman.Game;
import com.aor.starman.controller.game.ArenaController;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.states.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class ArenaControllerTest {

    private ArenaController arenaController;
    private Game gameMock;
    private GUI guiMock;
    private Arena arenaMock;


    @BeforeEach
    void setUp() {
        gameMock = mock(Game.class);
        guiMock = mock(GUI.class);
        arenaMock = mock(Arena.class);

        arenaController = new ArenaController(arenaMock);
    }

    @Test
    void testQuitAction() throws IOException {
        arenaController.step(gameMock, GUI.ACTION.QUIT, 1000);

        verify(gameMock).setState(any(MenuState.class));

        verifyNoMoreInteractions(arenaMock);
    }
}
