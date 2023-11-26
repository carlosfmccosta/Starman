package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Heart;

public class HeartViewer implements ElementViewer<Heart> {
    @Override
    public void draw(Heart heart, GUI gui) {
        gui.drawHeart(heart.getPosition());
    }
}
