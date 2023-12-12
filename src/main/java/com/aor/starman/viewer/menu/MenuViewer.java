package com.aor.starman.viewer.menu;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.menu.Menu;
import com.aor.starman.viewer.Viewer;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu menu) {
        super(menu);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(2, 5), "BOWIE THE STARMAN", "#FFFFFF");

        for (int i = 0; i < getModel().getNumberEntries(); i++)
            gui.drawText(
                    new Position(5, 7 + i),
                    getModel().getEntry(i),
                    getModel().isSelected(i) ? "#FFD700" : "#FFFFFF");
    }
}
