package com.aor.starman.gui;

import com.aor.starman.model.Position;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class LanternaGUITest {
    private Screen screen;
    private LanternaGUI gui;
    private TextGraphics tg;

    @BeforeEach
    void setUp() {
        screen = Mockito.mock(Screen.class);
        tg = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(tg);

        gui = new LanternaGUI(screen);
    }


    @Test
    void drawStarman() {
        gui.drawStarman(new Position(1, 1));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(255, 215, 0));
        Mockito.verify(tg, Mockito.times(1)).putString(1, 2, "@");
    }

    @Test
    void drawWall() {
        gui.drawWall(new Position(3, 3));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(128,128,128));
        Mockito.verify(tg, Mockito.times(1)).putString(3, 4, "#");
    }

    @Test
    void drawHunter() {
        gui.drawHunter(new Position(2, 2));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(3, 204, 0));
        Mockito.verify(tg, Mockito.times(1)).putString(2, 3, "H");
    }

    @Test
    void drawGuardian() {
        gui.drawGuardian(new Position(4, 4));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(3, 204, 0));
        Mockito.verify(tg, Mockito.times(1)).putString(4, 5, "G");
    }

    @Test
    void drawStar() {
        gui.drawStar(new Position(5, 5));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(255, 215, 0));
        Mockito.verify(tg, Mockito.times(1)).putString(5, 6, "X");
    }

    @Test
    void drawHeart() {
        gui.drawHeart(new Position(6, 6));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(255, 0, 0));
        Mockito.verify(tg, Mockito.times(1)).putString(6, 7, "+");
    }

    @Test
    void drawBullet() {
        gui.drawBullet(new Position(7, 7));

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(125, 249, 255));
        Mockito.verify(tg, Mockito.times(1)).putString(7, 8, "o");
    }

    @Test
    void drawText() {
        gui.drawText(new Position(1, 1), "Hello World", "#336699");

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(51, 102, 153));
        Mockito.verify(tg, Mockito.times(1)).putString(1, 1, "Hello World");
    }
}
