package com.aor.starman.model;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.*;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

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
    public void monsterHere(@ForAll int hp, @ForAll int damage) {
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

    @Test
    public void killGuardians() {
        List<Monster> monsters = new ArrayList<>();
        monsters.add(new Hunter(0,0));
        monsters.add(new Guardian(1,1));
        monsters.add(new Hunter(2,2));
        monsters.add(new Guardian(3,3));
        monsters.add(new Guardian(4,4));
        arena.setMonsters(monsters);

        arena.killGuardians();

        assertEquals(2, arena.getMonsters().size());
    }

    @Test
    public void spawnMonster_ValidEmptyPosition_AddsMonsterToList() {
        Monster monster = new Guardian(3, 3);
        assertTrue(arena.isEmpty(monster.getPosition()));
        arena.spawnMonster(monster);
        assertTrue(arena.getMonsters().contains(monster));
    }

    @Test
    public void spawnMonster_InvalidPosition_DoesNotAddMonsterToList() {
        Monster monster = new Hunter(15, 15);
        arena.spawnMonster(monster);
        assertFalse(arena.getMonsters().contains(monster));
    }

    @Test
    public void spawnHeart() {
        Heart heart = new Heart(4, 4);
        arena.spawnHeart(heart);
        assertTrue(arena.getHearts().contains(heart));
    }

    @Test
    public void spawnStar() {
        Star star = new Star(5, 5);
        arena.spawnStar(star);
        assertEquals(star, arena.getStar());
        long guardianCount = arena.getMonsters().stream().filter(monster -> monster instanceof Guardian).count();
        assertEquals(4, guardianCount);

        assertTrue(arena.getMonsters().stream().anyMatch(guardian ->
                guardian.getPosition().equals(new Position(5, 4)) // Up
        ));

        assertTrue(arena.getMonsters().stream().anyMatch(guardian ->
                guardian.getPosition().equals(new Position(5, 6)) // Down
        ));

        assertTrue(arena.getMonsters().stream().anyMatch(guardian ->
                guardian.getPosition().equals(new Position(4, 5)) // Left
        ));

        assertTrue(arena.getMonsters().stream().anyMatch(guardian ->
                guardian.getPosition().equals(new Position(6, 5)) // Right
        ));
    }

    @Test
    public void removeHeart() {
        Heart heart1 = new Heart(2, 2);
        Heart heart2 = new Heart(3, 3);
        Heart heart3 = new Heart(4, 4);
        arena.spawnHeart(heart1);
        arena.spawnHeart(heart2);
        arena.spawnHeart(heart3);

        arena.removeHeart(heart2);

        List<Heart> hearts = arena.getHearts();
        assertFalse(hearts.contains(heart2));
        assertEquals(2, hearts.size());
    }

    @Test
    public void bulletMoveUp_MovesUpIfEmpty() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);

        arena.bulletMoveUp();

        assertEquals(new Position(5, 4), bullet.getPosition());
    }

    @Test
    public void bulletMoveDown_MovesDownIfEmpty() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);

        arena.bulletMoveDown();

        assertEquals(new Position(5, 6), bullet.getPosition());
    }

    @Test
    public void bulletMoveRight_MovesRightIfEmpty() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);

        arena.bulletMoveRight();

        assertEquals(new Position(6, 5), bullet.getPosition());
    }

    @Test
    public void bulletMoveLeft_MovesLeftIfEmpty() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);

        arena.bulletMoveLeft();

        assertEquals(new Position(4, 5), bullet.getPosition());
    }

    @Test
    public void bulletMoveUp_HitsMonster() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);
        arena.spawnMonster(new Monster(5, 4, 1, 1));

        arena.bulletMoveUp();

        assertNull(arena.getBullet());
        assertEquals(0, arena.getMonsters().get(0).getHp());
    }

    @Test
    public void bulletMoveDown_HitsMonster() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);
        arena.spawnMonster(new Monster(5, 6, 1, 1));

        arena.bulletMoveDown();

        assertNull(arena.getBullet());
        assertEquals(0, arena.getMonsters().get(0).getHp());
    }

    @Test
    public void bulletMoveRight_HitsMonster() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);
        arena.spawnMonster(new Monster(6, 5, 1, 1));

        arena.bulletMoveRight();

        assertNull(arena.getBullet());
        assertEquals(0, arena.getMonsters().get(0).getHp());
    }

    @Test
    public void bulletMoveLeft_HitsMonster() {
        Bullet bullet = new Bullet(5, 5);
        arena.setBullet(bullet);
        arena.spawnMonster(new Monster(4, 5, 1, 1));

        arena.bulletMoveLeft();

        assertNull(arena.getBullet());
        assertEquals(0, arena.getMonsters().get(0).getHp());
    }

    @Test
    public void starmanMoveUp_EmptyPosition() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);

        arena.StarmanMoveUp();

        assertEquals(new Position(5, 4), starman.getPosition());
    }

    @Test
    public void starmanMoveDown_EmptyPosition() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);

        arena.StarmanMoveDown();

        assertEquals(new Position(5, 6), starman.getPosition());
    }

    @Test
    public void starmanMoveRight_EmptyPosition() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);

        arena.StarmanMoveRight();

        assertEquals(new Position(6, 5), starman.getPosition());
    }

    @Test
    public void starmanMoveLeft_EmptyPosition() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);

        arena.StarmanMoveLeft();

        assertEquals(new Position(4, 5), starman.getPosition());
    }

    @Test
    public void starmanMoveUp_BlockedByWall() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);
        arena.setWalls(Arrays.asList(new Wall(5, 4))); // Wall above the starman

        arena.StarmanMoveUp();

        assertEquals(new Position(5, 5), starman.getPosition());
    }


    @Test
    public void starmanMoveDown_BlockedByWall() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);
        arena.setWalls(Arrays.asList(new Wall(5, 6))); // Wall below the starman

        arena.StarmanMoveDown();

        assertEquals(new Position(5, 5), starman.getPosition());
    }

    @Test
    public void starmanMoveRight_BlockedByWall() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);
        arena.setWalls(Arrays.asList(new Wall(6, 5))); // Wall right of the starman

        arena.StarmanMoveRight();

        assertEquals(new Position(5, 5), starman.getPosition());
    }

    @Test
    public void starmanMoveLeft_BlockedByWall() {
        Starman starman = new Starman(5, 5);
        arena.setStarman(starman);
        arena.setWalls(Arrays.asList(new Wall(4, 5))); // Wall left of the starman

        arena.StarmanMoveLeft();

        assertEquals(new Position(5, 5), starman.getPosition());
    }


    @Test
    public void monsterMove_HunterFollowsStarman() {
        Starman starman = new Starman(4, 4);
        Hunter hunter = mock(Hunter.class);
        when(hunter.getPosition()).thenReturn(new Position(5, 6));

        arena.setStarman(starman);
        arena.spawnMonster(hunter);

        arena.monsterMove();

        verify(hunter).setPosition(new Position(5, 5));
    }


    @Test
    public void monsterMove_GuardianNearStar_FarFromStarman() {
        Starman starman = mock(Starman.class);
        when(starman.getPosition()).thenReturn(new Position(9, 9));
        Star star = mock(Star.class);
        when(star.getPosition()).thenReturn(new Position(0, 0));

        Guardian guardian = mock(Guardian.class);
        when(guardian.getPosition()).thenReturn(new Position(3, 4));

        arena.setStarman(starman);
        arena.setStar(star);
        arena.spawnMonster(guardian);

        arena.monsterMove();

        Monster guardianFromArena = arena.getMonsters().get(0);

        Position guardianPosition = guardianFromArena.getPosition();

        assertTrue(guardianPosition.distance(star.getPosition()) <= 5);
    }

    @Test
    public void monsterMove_GuardianNearStarman() {
        Starman starman = new Starman(4, 4);
        Guardian guardian = mock(Guardian.class);
        when(guardian.getPosition()).thenReturn(new Position(5, 6));

        arena.setStarman(starman);
        arena.spawnMonster(guardian);

        arena.monsterMove();

        verify(guardian).setPosition(new Position(5, 5));
    }

    @Test
    public void monsterMove_GuardianFarFromStarmanAndStar() {
        Starman starman = new Starman(10, 10);
        Star star = new Star(0,0);
        Guardian guardian = mock(Guardian.class);
        when(guardian.getPosition()).thenReturn(new Position(5, 6));

        arena.setStarman(starman);
        arena.setStar(star);
        arena.spawnMonster(guardian);

        arena.monsterMove();

        verify(guardian).setPosition(new Position(5, 5));
    }

}
