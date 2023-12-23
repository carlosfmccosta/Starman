package com.aor.starman.controller;

import com.aor.starman.controller.game.BulletController;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;
import com.aor.starman.model.game.elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class BulletControllerTest {
    private BulletController bulletController;
    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = Mockito.mock(Arena.class);
        bulletController = new BulletController(arena);
    }

    @Test
    void testShootBullet() {
        Starman starmanMock = Mockito.mock(Starman.class);
        when(arena.getStarman()).thenReturn(starmanMock);
        when(starmanMock.getPosition()).thenReturn(new Position(3, 3));

        bulletController.shoot(GUI.ACTION.W);
        bulletController.shoot(GUI.ACTION.D);
        bulletController.shoot(GUI.ACTION.S);
        bulletController.shoot(GUI.ACTION.A);

        verify(arena, times(1)).spawnBullet(new Bullet(new Position(3, 3), 0, -1)); // W (Up)
        verify(arena, times(1)).spawnBullet(new Bullet(new Position(3, 3), 1, 0)); // D (Right)
        verify(arena, times(1)).spawnBullet(new Bullet(new Position(3, 3), 0, 1)); // S (Down)
        verify(arena, times(1)).spawnBullet(new Bullet(new Position(3, 3), -1, 0)); // A (Left)
    }

    @Test
    void testBulletHitsNothing() throws IOException {
        Bullet bulletMock = Mockito.mock(Bullet.class);
        List<Bullet> bullets = new ArrayList<>();
        bullets.add(bulletMock);

        when(arena.getBullets()).thenReturn(bullets);
        when(bulletMock.getPosition()).thenReturn(new Position(3, 3));

        bulletController.step(null, null, 251);

        verify(bulletMock, times(1)).move();
    }

}
