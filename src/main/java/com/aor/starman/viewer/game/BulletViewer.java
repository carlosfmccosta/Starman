package com.aor.starman.viewer.game;

import com.aor.starman.gui.GUI;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Starman;

public class BulletViewer implements ElementViewer<Bullet> {
    @Override
    public void draw(Bullet bullet, GUI gui) {
        gui.drawBullet(bullet.getPosition());
    }
}
