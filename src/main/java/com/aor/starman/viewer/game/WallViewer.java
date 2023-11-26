package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Wall;

public class WallViewer implements ElementViewer<Wall> {
    @Override
    public void draw(Wall wall, GUI gui) {
        gui.drawWall(wall.getPosition());
    }

}
