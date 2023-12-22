package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Star;
import com.aor.starman.viewer.game.StarViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class StarViewerTest {
    private Star star;
    private StarViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        star = new Star(10, 10);
        viewer = new StarViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawElement() {
        viewer.draw(star, gui);
        Mockito.verify(gui, Mockito.times(1)).drawStar(star.getPosition());
    }
}
