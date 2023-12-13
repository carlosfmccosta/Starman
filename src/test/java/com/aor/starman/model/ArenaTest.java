package com.aor.starman.model;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.*;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ArenaTest {

    private Arena arena;

    @BeforeEach
    public void setup() {
        arena = new Arena(10, 10); // Assuming a 10x10 grid for testing
    }

    @Test
    public void isEmpty_ShouldReturnTrueWhenPositionIsEmpty() {
        Wall wall = new Wall(new Position(5, 5));
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);
        arena.setWalls(walls);

        assertTrue(arena.isEmpty(new Position(1, 1)));
    }

    @Test
    public void isEmpty_ShouldReturnFalseWhenPositionIsNotEmpty() {
        Wall wall = new Wall(new Position(5, 5));
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);
        arena.setWalls(walls);

        assertFalse(arena.isEmpty(new Position(5, 5)));
    }


    @Test
    public void isWithinBoundaries_ShouldReturnTrueWhenPositionIsWithinBoundaries() {
        assertTrue(arena.isWithinBoundaries(new Position(0, 0)));
        assertTrue(arena.isWithinBoundaries(new Position(5, 5)));
    }

    @Test
    public void isWithinBoundaries_ShouldReturnFalseWhenPositionIsNotWithinBoundaries() {
        assertFalse(arena.isWithinBoundaries(new Position(11, 5)));
    }

    @Test
    public void isValidMonsterMove_ShouldReturnFalse_WhenOccupiedByWall() {
        Wall wall = new Wall(new Position(5, 5));
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);
        arena.setWalls(walls);

        assertFalse(arena.isValidMonsterMove(new Position(5, 5)));
    }

    @Test
    public void isValidMonsterMove_ShouldReturnFalse_WhenOutsideBoundaries() {
        assertFalse(arena.isValidMonsterMove(new Position(-1, 5))); // outside left boundary
        assertFalse(arena.isValidMonsterMove(new Position(11, 5))); // outside right boundary
        assertFalse(arena.isValidMonsterMove(new Position(5, -1))); // outside top boundary
        assertFalse(arena.isValidMonsterMove(new Position(5, 11))); // outside bottom boundary
    }

    @Test
    public void isValidMonsterMove_ShouldReturnFalse_WhenOccupiedByAnotherMonster() {
        Monster monster = new Monster(new Position(2, 2), 10, 1);
        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster);
        arena.setMonsters(monsters);

        assertFalse(arena.isValidMonsterMove(new Position(2, 2)));
    }

    @Test
    public void isValidMonsterMove_ShouldReturnTrue_WhenNothingInPosition() {
        assertTrue(arena.isValidMonsterMove(new Position(3, 3)));
    }

    @Test
    public void isValidMonsterMove_ShouldReturnFalse_WhenOccupiedByStar() {
        Star star = new Star(new Position(4, 4));
        arena.setStar(star);

        assertFalse(arena.isValidMonsterMove(new Position(4, 4)));
    }

    @Test
    public void isValidMonsterMove_ShouldReturnTrue_WhenOccupiedByHeart() {
        Heart heart = new Heart(new Position(6, 6));
        List<Heart> hearts = new ArrayList<>();
        hearts.add(heart);
        arena.setHearts(hearts);

        assertTrue(arena.isValidMonsterMove(new Position(6, 6)));
    }

    @Test
    public void isValidMonsterMove_ShouldReturnTrue_WhenOccupiedByStarman() {
        Starman starman = new Starman(new Position(3, 3));
        arena.setStarman(starman);

        assertTrue(arena.isValidMonsterMove(new Position(3, 3)));
    }

    @Test
    public void isValidStarmanMove_ShouldReturnTrue_WhenPositionIsEmptyAndWithinBoundaries() {
        assertTrue(arena.isValidStarmanMove(new Position(3, 3)));
    }

    @Test
    public void isValidStarmanMove_ShouldReturnFalse_WhenPositionIsOccupiedByWall() {
        Wall wall = new Wall(new Position(5, 5));
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);
        arena.setWalls(walls);

        assertFalse(arena.isValidStarmanMove(new Position(5, 5)));
    }

    @Test
    public void isValidStarmanMove_ShouldReturnFalse_WhenPositionIsOutsideBoundaries() {
        assertFalse(arena.isValidStarmanMove(new Position(-1, 5))); // outside left boundary
        assertFalse(arena.isValidStarmanMove(new Position(11, 5))); // outside right boundary
        assertFalse(arena.isValidStarmanMove(new Position(5, -1))); // outside top boundary
        assertFalse(arena.isValidStarmanMove(new Position(5, 11))); // outside bottom boundary
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnTrue_WhenPositionIsEmptyAndWithinBoundaries() {
        Starman starman = mock(Starman.class);
        arena.setStarman(starman);
        when(starman.getPosition()).thenReturn(new Position(0, 0));
        assertTrue(arena.isValidStarAndHeartSpawn(new Position(3, 3)));
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnFalse_WhenPositionIsOccupiedByWall() {
        Wall wall = new Wall(new Position(5, 5));
        List<Wall> walls = new ArrayList<>();
        walls.add(wall);
        arena.setWalls(walls);

        assertFalse(arena.isValidStarAndHeartSpawn(new Position(5, 5)));
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnFalse_WhenPositionIsOutsideBoundaries() {
        assertFalse(arena.isValidStarAndHeartSpawn(new Position(-1, 5))); // outside left boundary
        assertFalse(arena.isValidStarAndHeartSpawn(new Position(11, 5))); // outside right boundary
        assertFalse(arena.isValidStarAndHeartSpawn(new Position(5, -1))); // outside top boundary
        assertFalse(arena.isValidStarAndHeartSpawn(new Position(5, 11))); // outside bottom boundary
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnFalse_WhenPositionIsOccupiedByMonster() {
        Monster monster = new Monster(new Position(4, 4), 10, 1);
        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster);
        arena.setMonsters(monsters);

        assertFalse(arena.isValidStarAndHeartSpawn(new Position(4, 4)));
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnFalse_WhenPositionIsOccupiedByStarman() {
        Starman starman = new Starman(new Position(3, 3));
        arena.setStarman(starman);

        assertFalse(arena.isValidStarAndHeartSpawn(new Position(3, 3)));
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnFalse_WhenPositionIsOccupiedByStar() {
        Starman starman = mock(Starman.class);
        arena.setStarman(starman);
        when(starman.getPosition()).thenReturn(new Position(0, 0));
        Star star = new Star(new Position(6, 6));
        arena.setStar(star);

        assertFalse(arena.isValidStarAndHeartSpawn(new Position(6, 6)));
    }

    @Test
    public void isValidStarAndHeartSpawn_ShouldReturnFalse_WhenPositionIsOccupiedByHeart() {
        Starman starman = mock(Starman.class);
        arena.setStarman(starman);
        when(starman.getPosition()).thenReturn(new Position(0, 0));
        Heart heart = new Heart(new Position(8, 8));
        List<Heart> hearts = new ArrayList<>();
        hearts.add(heart);
        arena.setHearts(hearts);

        assertFalse(arena.isValidStarAndHeartSpawn(new Position(8, 8)));
    }

    @Test
    public void isStar_ShouldReturnFalse_WhenStarIsNull() {
        assertFalse(arena.isStar(new Position(3, 3)));
    }

    @Test
    public void isStar_ShouldReturnTrue_WhenPositionMatchesStarPosition() {
        Star star = new Star(new Position(5, 5));
        arena.setStar(star);

        assertTrue(arena.isStar(new Position(5, 5)));
    }

    @Test
    public void isStar_ShouldReturnFalse_WhenPositionDoesNotMatchStarPosition() {
        Star star = new Star(new Position(7, 7));
        arena.setStar(star);

        assertFalse(arena.isStar(new Position(3, 3)));
    }

    @Test
    public void isHeart_ShouldReturnFalse_WhenNoHeartsInArena() {
        assertFalse(arena.isHeart(new Position(5, 5)));
    }

    @Test
    public void isHeart_ShouldReturnTrue_WhenPositionMatchesHeartPosition() {
        Heart heart = new Heart(new Position(8, 8));
        List<Heart> hearts = new ArrayList<>();
        hearts.add(heart);
        arena.setHearts(hearts);

        assertTrue(arena.isHeart(new Position(8, 8)));
    }

    @Test
    public void isHeart_ShouldReturnFalse_WhenPositionDoesNotMatchAnyHeartPosition() {
        Heart heart = new Heart(new Position(6, 6));
        List<Heart> hearts = new ArrayList<>();
        hearts.add(heart);
        arena.setHearts(hearts);

        assertFalse(arena.isHeart(new Position(3, 3)));
    }

    @Test
    public void monsterHere_ShouldReturnNull_WhenNoMonstersInArena() {
        assertNull(arena.monsterHere(new Position(5, 5)));
    }

    @Test
    public void monsterHere_ShouldReturnMonster_WhenPositionMatchesMonsterPosition() {
        Monster monster = mock(Monster.class);
        when(monster.getPosition()).thenReturn(new Position(6, 6));

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster);
        arena.setMonsters(monsters);

        assertEquals(monster, arena.monsterHere(new Position(6, 6)));
    }

    @Test
    public void monsterHere_ShouldReturnNull_WhenPositionDoesNotMatchAnyMonsterPosition() {
        Monster monster = mock(Monster.class);
        when(monster.getPosition()).thenReturn(new Position(4, 4));

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster);
        arena.setMonsters(monsters);

        assertNull(arena.monsterHere(new Position(3, 3)));
    }

    @Test
    public void killGuardians_ShouldRemoveAllGuardians() {
        Monster guardian1 = new Guardian(new Position(5, 5));
        Monster guardian2 = new Guardian(new Position(3, 3));
        Monster monster = new Monster(new Position(6, 6), 3, 1);

        List<Monster> monsters = new ArrayList<>();
        monsters.add(guardian1);
        monsters.add(guardian2);
        monsters.add(monster);
        arena.setMonsters(monsters);

        arena.killGuardians();

        assertEquals(1, arena.getMonsters().size());
    }

    @Test
    public void killGuardians_ShouldNotRemoveNonGuardians() {
        Monster monster1 = new Monster(new Position(5, 5), 3, 1);
        Monster monster2 = new Monster(new Position(3, 3), 2, 2);

        List<Monster> monsters = new ArrayList<>();
        monsters.add(monster1);
        monsters.add(monster2);
        arena.setMonsters(monsters);

        arena.killGuardians();

        assertEquals(2, arena.getMonsters().size());
    }

    @Test
    public void spawnMonster_ShouldAddMonster_WhenMoveIsValid() {
        Monster monster = new Monster(new Position(5, 5), 3, 1);

        arena.spawnMonster(monster);

        assertEquals(1, arena.getMonsters().size());
    }

    @Test
    public void spawnMonster_ShouldNotAddMonster_WhenMoveIsInvalid() {
        Monster monster = new Monster(new Position(11, 11), 3, 1);

        arena.spawnMonster(monster);

        assertEquals(0, arena.getMonsters().size());
    }

    @Test
    public void spawnBullet_ShouldAddBulletToArena() {
        Bullet bullet = new Bullet(new Position(3, 3), 1, 1);

        arena.spawnBullet(bullet);

        assertEquals(1, arena.getBullets().size());
    }

    @Test
    public void spawnHeart_ShouldAddHeartToArena() {
        Heart heart = new Heart(new Position(7, 7));

        arena.spawnHeart(heart);

        assertEquals(1, arena.getHearts().size());
    }

    @Property
    public void point_ShouldIncrementScoreByOne(@ForAll int initialScore) {
        Arena arena = new Arena(10, 10);
        arena.setScore(initialScore);
        arena.point();
        assertEquals(initialScore + 1, arena.getScore());
    }

    @Test
    public void collideStarmanMonster_ShouldHitStarman_WhenStarmanCollidesWithMonster() {
        Starman starman = new Starman(new Position(5, 5));
        Monster monster = mock(Monster.class);
        when(monster.getPosition()).thenReturn(new Position(5, 5));
        when(monster.getDamage()).thenReturn(1);

        arena.setStarman(starman);
        arena.getMonsters().add(monster);

        arena.collideStarmanMonster();

        assertEquals(9, starman.getHP());
    }

    @Test
    public void collideStarmanStar_ShouldUpdateArena_WhenStarmanCollidesWithStar() {
        Starman starman = new Starman(new Position(5, 5));
        Star star = new Star(new Position(5, 5));
        arena.setStar(star);

        List<Monster> guardians = new ArrayList<>();
        guardians.add(new Guardian(new Position(6, 6)));
        arena.setMonsters(guardians);

        arena.setStarman(starman);

        arena.collideStarmanStar();

        assertNull(arena.getStar());
        assertTrue(arena.getMonsters().isEmpty());
    }

    @Test
    public void collideStarmanHeart_ShouldIncreaseStarmanHP_WhenStarmanCollidesWithHeart() {
        Starman starman = new Starman(new Position(5, 5));
        Heart heart = new Heart(new Position(5, 5));
        List<Heart> hearts = new ArrayList<>();
        hearts.add(heart);
        arena.setHearts(hearts);

        arena.setStarman(starman);

        arena.collideStarmanHeart();

        assertTrue(arena.getHearts().isEmpty());
        assertEquals(11, starman.getHP());
    }

}
