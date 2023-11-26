package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Guardian;

public class GuardianViewer implements ElementViewer<Guardian> {
    @Override
    public void draw(Guardian guardian, GUI gui) {
        gui.drawGuardian(guardian.getPosition());
    }
}
