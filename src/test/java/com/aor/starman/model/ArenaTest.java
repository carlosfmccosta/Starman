package com.aor.starman.model;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.*;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void setAndGetMonsters() {

        Monster monster1 = new Monster(2, 2, 2, 2);
        Monster monster2 = new Monster(3, 3, 3, 3);
        Monster monster3 = new Monster(4, 4, 4, 4);
        Monster monster4 = new Monster(5, 5, 5, 5);
        Monster monster5 = new Monster(6, 6, 6, 6);

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster1);
        monsters.add(monster2);
        monsters.add(monster3);
        monsters.add(monster4);
        monsters.add(monster5);


        arena.setMonsters(monsters);

        assertEquals(monsters, arena.getMonsters());
    }


    @Test
    public void setAndGetHearts() {

        Heart heart1 = new Heart(2, 2);
        Heart heart2 = new Heart(3, 3);
        Heart heart3 = new Heart(4, 4);

        List<Heart> hearts = new ArrayList<>();
        hearts.add(heart1);
        hearts.add(heart2);
        hearts.add(heart3);

        arena.setHearts(hearts);

        assertEquals(hearts, arena.getHearts());
    }

    @Test
    public void isEmpty() {
        Position emptyPosition = new Position(5, 5);
        assertTrue(arena.isEmpty(emptyPosition));
    }

    @Test
    public void isNotEmpty() {
        Position wallPosition = new Position(3, 3);
        Wall wall = new Wall(3, 3);
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);
        arena.setWalls(walls);
        assertFalse(arena.isEmpty(wallPosition));
    }


    @Test
    public void isStar() {
        Star star = new Star(5, 5);
        arena.setStar(star);
        assertTrue(arena.isStar(new Position(5, 5)));
    }

    @Test
    public void isNotStar() {
        Star star = new Star(5, 5);
        arena.setStar(star);
        assertFalse(arena.isStar(new Position(3, 3)));
    }

    @Test
    public void isHeart() {
        Heart heart = new Heart(3, 3);
        arena.spawnHeart(heart);
        assertTrue(arena.isHeart(new Position(3, 3)));
    }

    @Test
    public void isNotHeart() {
        Heart heart = new Heart(2, 2);
        arena.spawnHeart(heart);
        assertFalse(arena.isHeart(new Position(5, 5)));
    }

    @Test
    public void isWithinBoundaries() {
        assertTrue(arena.isWithinBoundaries(new Position(5, 5)));
    }

    @Test
    public void isNotWithinBoundaries_Positive() {
        assertFalse(arena.isWithinBoundaries(new Position(15, 15)));
    }

    @Test
    public void isNWithinBoundaries_Edge() {
        assertTrue(arena.isWithinBoundaries(new Position(10, 10)));
    }

    @Test
    public void isNotWithinBoundaries_Negative() {
        assertFalse(arena.isWithinBoundaries(new Position(-1, -1)));
    }

    @Property
    public void monsterHere_WhenMonsterExistsAtPosition_ReturnsMonster(@ForAll int hp, @ForAll int damage) {
        arena = new Arena(10,10);

        Monster monster1 = new Monster(2, 2, hp, damage);
        Monster monster2 = new Monster(5, 5, hp, damage);
        Monster monster3 = new Monster(7, 7, hp, damage);

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster1);
        monsters.add(monster2);
        monsters.add(monster3);

        arena.setMonsters(monsters);

        Monster foundMonster = arena.monsterHere(new Position(5, 5));
        assertNotNull(foundMonster);
        assertEquals(5, foundMonster.getPosition().getX());
        assertEquals(5, foundMonster.getPosition().getY());
        assertEquals(hp, foundMonster.getHp());
        assertEquals(damage, foundMonster.getDamage());
    }

    @Property
    public void noMonsterHere(@ForAll int hp, @ForAll int damage) {
        Arena arena = new Arena(10, 10);

        Monster monster1 = new Monster(2, 2, hp, damage);
        Monster monster2 = new Monster(5, 5, hp, damage);
        Monster monster3 = new Monster(7, 7, hp, damage);

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster1);
        monsters.add(monster2);
        monsters.add(monster3);

        arena.setMonsters(monsters);

        Monster foundMonster = arena.monsterHere(new Position(4, 4));
        assertNull(foundMonster);
    }

}
