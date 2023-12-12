package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Star;

public class StarViewer implements ElementViewer<Star> {
    @Override
    public void draw(Star star, GUI gui) {
        if (star != null) gui.drawStar(star.getPosition());
    }
}
