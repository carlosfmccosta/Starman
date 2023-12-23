package com.aor.starman.controller;

import com.aor.starman.Game;
import com.aor.starman.controller.game.MonsterController;
import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Hunter;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class MonsterControllerTest {

    private MonsterController monsterController;
    private Arena arenaMock;

    @BeforeEach
    void setup() {
        arenaMock = mock(Arena.class);
        monsterController = new MonsterController(arenaMock);
    }

    @Test
    void testMonsterSpawn() throws IOException {
        Game game = mock(Game.class);
        GUI.ACTION action = GUI.ACTION.UP;
        long time = 5001;

        when(arenaMock.getWidth()).thenReturn(10);
        when(arenaMock.getHeight()).thenReturn(10);
        when(arenaMock.isValidMonsterMove(any())).thenReturn(true);
        when(arenaMock.getMonsters()).thenReturn(new ArrayList<>());

        monsterController.step(game, action, time);

        verify(arenaMock).spawnMonster(any(Hunter.class));
    }

    @Test
    void testMonsterMoveAndInteractions() throws IOException {
        Game game = mock(Game.class);
        GUI.ACTION action = GUI.ACTION.UP;
        long time = 501;

        List<Monster> monsters = new ArrayList<>();
        monsters.add(new Hunter(new Position(5, 5)));

        List<Bullet> bullets = new ArrayList<>();
        bullets.add(new Bullet(new Position(4, 5), 0, 0));

        when(arenaMock.getMonsters()).thenReturn(monsters);
        when(arenaMock.getBullets()).thenReturn(bullets);
        when(arenaMock.getWidth()).thenReturn(10);
        when(arenaMock.getHeight()).thenReturn(10);
        when(arenaMock.isValidMonsterMove(any())).thenReturn(true);
        when(arenaMock.getStarman()).thenReturn(new Starman(new Position(0, 4)));

        monsterController.step(game, action, time);

        assertEquals(0, monsters.size());
    }
}

