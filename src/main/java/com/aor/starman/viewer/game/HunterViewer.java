package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Hunter;

public class HunterViewer implements ElementViewer<Hunter> {
    @Override
    public void draw(Hunter hunter, GUI gui) {
        gui.drawHunter(hunter.getPosition());
    }
}
