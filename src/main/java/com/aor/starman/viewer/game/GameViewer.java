package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.*;
import com.aor.starman.viewer.Viewer;

import java.util.List;

public class GameViewer extends Viewer<Arena> {
    public GameViewer(Arena arena) {
        super(arena);
    }

    @Override
    public void drawElements(GUI gui) {
        drawElements(gui, getModel().getWalls(), new WallViewer());
        drawElement(gui, getModel().getStar(), new StarViewer());
        drawElements(gui, getModel().getBullets(), new BulletViewer());
        drawElements(gui, getModel().getHearts(), new HeartViewer());
        drawElement(gui, getModel().getStarman(), new StarmanViewer());

        for (Monster monster : getModel().getMonsters()) {
            if (monster instanceof Hunter) {
                drawElement(gui, (Hunter) monster, new HunterViewer());
            } else if (monster instanceof Guardian) {
                drawElement(gui, (Guardian) monster, new GuardianViewer());
            }
        }

        gui.drawText(new Position(0, 0), "HP: " + getModel().getStarman().getHP(), "#FFD700");
        gui.drawText(new Position(getModel().getWidth() - 9, 0), "Score: " + getModel().getScore(), "#FFD700");
    }

    private <T extends Element> void drawElements(GUI gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends Element> void drawElement(GUI gui, T element, ElementViewer<T> viewer) {
        viewer.draw(element, gui);
    }
}
