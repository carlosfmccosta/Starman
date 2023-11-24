package com.aor.starman.model.game.arena;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.elements.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

    public boolean isMonster(Position position) {
        for (Monster monster : monsters) {
            if (monster.getPosition() == position) return true;
        }
        return false;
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
        while (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getUp()));
        }
    }

    public void bulletMoveDown() {
        while (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getDown()));
        }
    }

    public void bulletMoveRight() {
        while (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getRight()));
        }
    }

    public void bulletMoveLeft() {
        while (isEmpty(bullet.getPosition()) && monsterHere(bullet.getPosition()) == null) {
            setBullet(new Bullet(bullet.getPosition().getLeft()));
        }
    }
}