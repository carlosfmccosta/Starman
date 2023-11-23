package com.aor.starman.model.game.arena;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.elements.*;

import java.util.ArrayList;
import java.util.List;

public class Arena {

    private final int width;
    private final int height;

    private Starman starman;

    private List<Wall> walls;

    private List<Bullet> bullets;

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

    public List<Bullet> getBullets() {
        return bullets;
    }

    public void setBullets(List<Bullet> bullets) {
        this.bullets = bullets;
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

}