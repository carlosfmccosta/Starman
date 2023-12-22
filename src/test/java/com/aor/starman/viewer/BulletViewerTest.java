package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.viewer.game.BulletViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class BulletViewerTest {
    private Bullet bullet;
    private BulletViewer viewer;
    private GUI gui;

    @BeforeEach
    void setUp() {
        bullet = new Bullet(10, 10, 10, 10);
        viewer = new BulletViewer();
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawElement() {
        viewer.draw(bullet, gui);
        Mockito.verify(gui, Mockito.times(1)).drawBullet(bullet.getPosition());
    }
}
