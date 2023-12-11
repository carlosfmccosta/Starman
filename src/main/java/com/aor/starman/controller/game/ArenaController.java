package com.aor.starman.controller.game;

import com.aor.starman.Game;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.menu.Menu;
import com.aor.starman.states.MenuState;

import java.io.IOException;

public class ArenaController extends GameController{

    private final StarmanController starmanController;
    private final MonsterController monsterController;
    private final BulletController bulletController;
    private final StarController starController;
    private final HeartController heartController;


    public ArenaController(Arena arena) {
        super(arena);
        this.starmanController = new StarmanController(arena);
        this.monsterController = new MonsterController(arena);
        this.bulletController = new BulletController(arena);
        this.starController = new StarController(arena);
        this.heartController = new HeartController(arena);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT || getModel().getStarman().getHP() == 0)
            game.setState(new MenuState(new Menu()));
        else {
            starmanController.step(game, action, time);
            monsterController.step(game, action, time);
            bulletController.step(game, action, time);
            starController.step(game, action, time);
            heartController.step(game, action, time);
        }
    }
}
