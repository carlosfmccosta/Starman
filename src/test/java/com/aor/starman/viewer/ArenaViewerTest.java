package com.aor.starman.viewer;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.*;
import com.aor.starman.viewer.game.GameViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;

public class ArenaViewerTest {
    private GUI gui;
    private GameViewer viewer;
    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena(10, 10);
        gui = Mockito.mock(GUI.class);
        viewer = new GameViewer(arena);
    }

    @Test
    void drawStarman() throws IOException {
        arena.setStarman(new Starman(5, 5));
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawStarman(new Position(5, 5));
        Mockito.verify(gui, Mockito.times(1)).drawStarman(Mockito.any(Position.class));
    }

    @Test
    void drawStar() throws IOException {
        arena.setStar(new Star(5, 5));
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawStar(new Position(5, 5));
        Mockito.verify(gui, Mockito.times(1)).drawStar(Mockito.any(Position.class));
    }



    @Test
    void drawWalls() throws IOException{
        arena.setWalls(Arrays.asList(new Wall(1, 2), new Wall(2, 3), new Wall(3, 4)));
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawWall(new Position(1, 2));
        Mockito.verify(gui, Mockito.times(1)).drawWall(new Position(2, 3));
        Mockito.verify(gui, Mockito.times(1)).drawWall(new Position(3, 4));
        Mockito.verify(gui, Mockito.times(3)).drawWall(Mockito.any(Position.class));
    }

    @Test
    void drawBullets() throws IOException {
        arena.setBullets(Arrays.asList(new Bullet(1, 2, 1, 1), new Bullet(2, 3, 3, 5), new Bullet(3, 4, 20, 230)));
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawBullet(new Position(1, 2));
        Mockito.verify(gui, Mockito.times(1)).drawBullet(new Position(2, 3));
        Mockito.verify(gui, Mockito.times(1)).drawBullet(new Position(3, 4));
        Mockito.verify(gui, Mockito.times(3)).drawBullet(Mockito.any(Position.class));
    }


    @Test
    void drawHearts() throws IOException {
        arena.setHearts(Arrays.asList(new Heart(1, 2), new Heart(2, 3), new Heart(3, 4)));
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawHeart(new Position(1, 2));
        Mockito.verify(gui, Mockito.times(1)).drawHeart(new Position(2, 3));
        Mockito.verify(gui, Mockito.times(1)).drawHeart(new Position(3, 4));
        Mockito.verify(gui, Mockito.times(3)).drawHeart(Mockito.any(Position.class));
    }

    @Test
    void drawMonsters() throws IOException {
        arena.setMonsters(Arrays.asList(new Hunter(1, 2), new Guardian(2, 3), new Hunter(3, 4)));
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(2)).drawHunter(Mockito.any(Position.class));
        Mockito.verify(gui, Mockito.times(1)).drawGuardian(new Position(2, 3));
    }










    @Test
    void refreshAndClear() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).clear();
        Mockito.verify(gui, Mockito.times(1)).refresh();
    }
}
