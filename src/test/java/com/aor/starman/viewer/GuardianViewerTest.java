package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Guardian;
import com.aor.starman.viewer.game.GuardianViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class GuardianViewerTest {
    private Guardian guardian;
    private GuardianViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        guardian = new Guardian(10, 10);
        viewer = new GuardianViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawElement() {
        viewer.draw(guardian, gui);
        Mockito.verify(gui, Mockito.times(1)).drawGuardian(guardian.getPosition());
    }
}
