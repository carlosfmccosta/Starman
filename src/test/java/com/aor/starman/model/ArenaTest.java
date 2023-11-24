package com.aor.starman.model;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Bullet;
import com.aor.starman.model.game.elements.Star;
import com.aor.starman.model.game.elements.Starman;
import com.aor.starman.model.game.elements.Wall;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArenaTest {

    private Arena arena;


    @BeforeEach
    public void setup(){
        arena = new Arena(10, 10);
    }

    @Test
    public void getWidth() {
        assertEquals(10, arena.getWidth());
    }

    @Test
    public void getHeight(){
        assertEquals(10, arena.getHeight());
    }

    @Test
    public void setAndGetStarman() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);
        assertEquals(starman, arena.getStarman());
    }


    @Test
    public void setAndGetWalls() {
        Wall wall1 = new Wall(1, 1);
        Wall wall2 = new Wall(2, 2);
        Wall wall3 = new Wall(3, 3);
        Wall wall4 = new Wall(4, 4);
        Wall wall5 = new Wall(5, 5);
        List<Wall> list = new ArrayList<>();
        list.add(wall1);
        list.add(wall2);
        list.add(wall3);
        list.add(wall4);
        list.add(wall5);
        arena.setWalls(list);
        assertEquals(list, arena.getWalls());
    }


    @Test
    public void setAndGetBullet() {
        Bullet bullet = new Bullet(1, 1);
        arena.setBullet(bullet);
        assertEquals(arena.getBullet(), bullet);
    }

    @Test
    public void setAndGetStar() {
        Star star = new Star(0,0);
        arena.setStar(star);
        assertEquals(arena.getStar(), star);
    }


}
