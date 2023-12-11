package com.aor.starman.states;

import com.aor.starman.controller.Controller;
import com.aor.starman.controller.menu.MenuController;
import com.aor.starman.model.menu.Menu;
import com.aor.starman.viewer.Viewer;
import com.aor.starman.viewer.menu.MenuViewer;


public class MenuState extends State<Menu> {
    public MenuState(Menu model) {
        super(model);
    }

    @Override
    protected Viewer<Menu> getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getController() {
        return new MenuController(getModel());
    }
}
