package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Starman;
import com.aor.starman.viewer.game.StarmanViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class StarmanViewerTest {
    private Starman starman;
    private StarmanViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        starman = new Starman(10, 10);
        viewer = new StarmanViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawElement() {
        viewer.draw(starman, gui);
        Mockito.verify(gui, Mockito.times(1)).drawStarman(starman.getPosition());
    }
}
