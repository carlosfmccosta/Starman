package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Heart;
import com.aor.starman.viewer.game.HeartViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class HeartViewerTest {
    private Heart heart;
    private HeartViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        heart = new Heart(10, 10);
        viewer = new HeartViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawElement() {
        viewer.draw(heart, gui);
        Mockito.verify(gui, Mockito.times(1)).drawHeart(heart.getPosition());
    }
}
