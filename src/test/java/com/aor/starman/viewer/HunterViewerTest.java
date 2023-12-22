package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Hunter;
import com.aor.starman.viewer.game.HunterViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class HunterViewerTest {
    private Hunter hunter;
    private HunterViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        hunter = new Hunter(10, 10);
        viewer = new HunterViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawElement() {
        viewer.draw(hunter, gui);
        Mockito.verify(gui, Mockito.times(1)).drawHunter(hunter.getPosition());
    }
}
