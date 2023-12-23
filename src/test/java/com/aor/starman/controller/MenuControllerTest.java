package com.aor.starman.controller;

import com.aor.starman.Game;
import com.aor.starman.controller.menu.MenuController;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.menu.Menu;
import com.aor.starman.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MenuControllerTest {

    private MenuController menuController;
    private Menu menuMock;
    private Game gameMock;

    @BeforeEach
    void setUp() {
        menuMock = mock(Menu.class);
        gameMock = mock(Game.class);

        menuController = new MenuController(menuMock);
    }

    @Test
    void testUpAction() throws IOException {
        menuController.step(gameMock, GUI.ACTION.UP, 1000);

        verify(menuMock).previousEntry();
    }

    @Test
    void testDownAction() throws IOException {
        menuController.step(gameMock, GUI.ACTION.DOWN, 1000);

        verify(menuMock).nextEntry();
    }

    @Test
    void testSelectExitAction() throws IOException {
        when(menuMock.isSelectedExit()).thenReturn(true);

        menuController.step(gameMock, GUI.ACTION.SELECT, 1000);

        verify(gameMock).setState(null);
    }

    @Test
    void testSelectStartAction() throws IOException {
        when(menuMock.isSelectedStart()).thenReturn(true);

        menuController.step(gameMock, GUI.ACTION.SELECT, 1000);

        verify(gameMock).setState(any(GameState.class));
    }
}

