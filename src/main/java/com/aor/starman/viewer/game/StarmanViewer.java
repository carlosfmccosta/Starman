package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Starman;

public class StarmanViewer implements ElementViewer<Starman> {
    @Override
    public void draw(Starman starman, GUI gui) {
        gui.drawStarman(starman.getPosition());
    }
}