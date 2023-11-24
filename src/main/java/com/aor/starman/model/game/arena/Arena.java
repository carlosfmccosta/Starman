package com.aor.starman.model.game.arena;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.elements.*;

import java.util.*;

public class Arena {

    private final int width;
    private final int height;

    private Starman starman;

    private List<Wall> walls;

    private Bullet bullet;

    private List<Monster> monsters;

    private Star star;

    private List<Heart> hearts;




    public Arena(int width, int height) {
        this.height = height;
        this.width = width;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Starman getStarman() {
        return starman;
    }

    public void setStarman(Starman starman) {
        this.starman = starman;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public Bullet getBullet() {
        return bullet;
    }

    public void setBullet(Bullet bullet) {
        this.bullet = bullet;
    }

    public List<Monster> getMonsters() {
        return monsters;
    }

    public void setMonsters(List<Monster> monsters) {
        this.monsters = monsters;
    }

    public Star getStar() {
        return star;
    }

    public void setStar(Star star) {
        this.star = star;
    }

    public List<Heart> getHearts() {
        return hearts;
    }

    public void setHearts(List<Heart> hearts) {
        this.hearts = hearts;
    }

    public boolean isEmpty(Position position) {
        for (Wall wall : walls) {
            if (wall.getPosition().equals(position)) return false;
        }
        return true;
    }
    

    public boolean isStar(Position position) {
        return (star.getPosition() == position);
    }

    public boolean isHeart(Position position) {
        for (Heart heart : hearts) {
            if (heart.getPosition() == position) return true;
        }
        return false;
    }

    public Monster monsterHere(Position position) {
        for (Monster monster : monsters) {
            if (monster.getPosition() == position) return monster;
        }
        return null;
    }

    public void killGuardians() {
        List<Monster> guardiansToRemove = new ArrayList<>();
        for (Monster monster : monsters) {
            if (monster instanceof Guardian) {
                guardiansToRemove.add(monster);
            }
        }
        monsters.removeAll(guardiansToRemove);
    }

    public void spawnMonster(Monster monster) {
        monsters.add(monster);
    }

    public void spawnHeart(Heart heart) {
        hearts.add(heart);
    }

    public void spawnStar(Star star) {
        this.star = star;
        int x = star.getPosition().getX();
        int y = star.getPosition().getY();
        Position up = new Position(x, y-1);
        Position down = new Position(x, y+1);
        Position left = new Position(x-1, y);
        Position right = new Position(x+1, y);
        if (isEmpty(up)) spawnMonster(new Guardian(up));
        if (isEmpty(down)) spawnMonster(new Guardian(down));
        if (isEmpty(left)) spawnMonster(new Guardian(left));
        if (isEmpty(right)) spawnMonster(new Guardian(right));
    }

    public void removeHeart(Heart heart) {
        for (Heart h : hearts) {
            if (Objects.equals(h, heart)) {
                hearts.remove(h);
                break;
            }
        }
    }

    public void bulletMoveUp() {
        if (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getUp()));
        }

        else setBullet(null);
    }

    public void bulletMoveDown() {
        if (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getDown()));
        }

        else setBullet(null);
    }

    public void bulletMoveRight() {
        if (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getRight()));
        }

        else setBullet(null);
    }

    public void bulletMoveLeft() {
        if (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getLeft()));
        }

        else setBullet(null);
    }

    public void monsterMove() {
        Iterator<Monster> iterator = monsters.iterator();
        while (iterator.hasNext()) {
            Monster monster = iterator.next();
            if (monster instanceof Hunter || (monster instanceof Guardian && monster.getPosition().distance(starman.getPosition()) <= 5)) {
                if (monster.getPosition().distanceX(starman.getPosition()) > monster.getPosition().distanceY(starman.getPosition()) && isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
                    if (starman.getPosition().getX() > monster.getPosition().getX()) {
                        monster.setPosition(monster.getPosition().getRight());
                    }
                    else {
                        monster.setPosition(monster.getPosition().getLeft());
                    }
                }
                else {
                    if (starman.getPosition().getY() > monster.getPosition().getY()) {
                        monster.setPosition(monster.getPosition().getDown());
                    }
                    else {
                        monster.setPosition(monster.getPosition().getUp());
                    }
                }
            }

            else {
                int n;
                Random random = new Random();
                boolean isValidMove = false;
                Position position = null;

                // Loop until a valid move within boundaries is found
                while (!isValidMove) {
                    n = random.nextInt(4); // Generates a random number between 0 and 3 (exclusive)

                    // Update newX and newY based on the random movement, staying within bounds
                    switch (n) {
                        case 0: // Up
                            position = monster.getPosition().getUp();
                            break;
                        case 1: // Right
                            position = monster.getPosition().getRight();
                            break;
                        case 2: // Down
                            position = monster.getPosition().getDown();
                            break;
                        case 3: // Left
                            position = monster.getPosition().getLeft();
                            break;
                    }

                    // Check if the new position is within the specified boundaries
                    if (position.distance(star.getPosition()) <= 5 || position != star.getPosition() || isEmpty(position)) {
                        isValidMove = true;
                    }
                }

                monster.setPosition(position);

            }
        }
    }
}