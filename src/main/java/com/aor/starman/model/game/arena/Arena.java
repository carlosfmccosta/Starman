package com.aor.starman.model.game.arena;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.elements.*;

import java.util.*;

public class Arena {

    private final int width;
    private final int height;

    private Starman starman;

    private List<Wall> walls = new ArrayList<>();

    private List<Bullet> bullets = new ArrayList<>();

    private List<Monster> monsters = new ArrayList<>();

    private Star star;

    private List<Heart> hearts = new ArrayList<>();

    private int score = 0;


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

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public boolean isEmpty(Position position) {
        for (Wall wall : walls) {
            if (wall.getPosition().equals(position)) return false;
        }
        return true;
    }

    public boolean isWithinBoundaries(Position position) {
        return (0 <= position.getX() && position.getX() <= width && 0 <= position.getY() && position.getY() <= height);
    }

    public boolean isValidMonsterMove(Position position) {
        //Monstros não podem pisar:
        return (isEmpty(position) && //Paredes
                isWithinBoundaries(position) && //Posições fora da arena
                monsterHere(position) == null && //Outros monstros
                !isHeart(position) && //Corações
                !isStar(position)); //Estrelas
    }

    public boolean isValidStarmanMove(Position position) {
        //Starman não pode pisar
        return (isEmpty(position) && //Paredes
                isWithinBoundaries(position)); //Posições fora da arena
    }

    public boolean isStar(Position position) {
        if (star == null) return false;
        else return (star.getPosition().equals(position));
    }

    public boolean isHeart(Position position) {
        for (Heart heart : hearts) {
            if (heart.getPosition().equals(position)) return true;
        }
        return false;
    }

    public Monster monsterHere(Position position) {
        for (Monster monster : monsters) {
            if (monster.getPosition().equals(position)) return monster;
        }
        return null;
    }

    public Heart heartHere(Position position) {
        for (Heart heart : hearts) {
            if (heart.getPosition().equals(position)) return heart;
        }
        return null;
    }

    public void killGuardians() {
        //Esta função mata todos os guardiões
        //Isto será usado mais tarde, pois quando uma estrela é apanhada, os seus guardiões morrem
        List<Monster> guardiansToRemove = new ArrayList<>();
        for (Monster monster : monsters) {
            if (monster instanceof Guardian) {
                guardiansToRemove.add(monster);
            }
        }
        monsters.removeAll(guardiansToRemove);
    }

    public void removeDeadMonsters() {
        Iterator<Monster> iterator = monsters.iterator();
        while (iterator.hasNext()) {
            Monster monster = iterator.next();
            if (monster.dead()) {
                iterator.remove();
            }
        }
    }

    public void spawnMonster(Monster monster) {
        if (isValidMonsterMove(monster.getPosition())) {
            monsters.add(monster);
        }
    }

    public void spawnBullet(Bullet bullet) {
        bullets.add(bullet);
    }


    public void spawnHeart(Heart heart) {
        hearts.add(heart);
    }

    public void spawnStar(Star star) {
        //Quando uma estrela aparece, ela tem 4 guardiões, que aparecem à sua volta
        this.star = star;
        spawnMonster(new Guardian(star.getPosition().getUp()));
        spawnMonster(new Guardian(star.getPosition().getDown()));
        spawnMonster(new Guardian(star.getPosition().getLeft()));
        spawnMonster(new Guardian(star.getPosition().getRight()));
    }

    public void removeHeart(Heart heart) {
        Iterator<Heart> iterator = hearts.iterator();
        while (iterator.hasNext()) {
            Heart h = iterator.next();
            if (Objects.equals(h, heart)) {
                iterator.remove();
                break; // Exit loop after removing the heart
            }
        }
    }


    public void bulletsMove() {
        for (Bullet bullet : bullets) bullet.move();
    }

    public void StarmanMoveUp() {
        if (isEmpty(starman.getPosition().getUp())) starman.setPosition(starman.getPosition().getUp());
    }

    public void StarmanMoveDown() {
        if (isEmpty(starman.getPosition().getDown())) starman.setPosition(starman.getPosition().getDown());
    }

    public void StarmanMoveRight() {
        if (isEmpty(starman.getPosition().getRight())) starman.setPosition(starman.getPosition().getRight());
    }

    public void StarmanMoveLeft() {
        if (isEmpty(starman.getPosition().getLeft())) starman.setPosition(starman.getPosition().getLeft());
    }

    public void monsterMove() {
        for (Monster monster : monsters) {
            monster.updateState(this);
            monster.move(this);
        }
    }



    public void point() {
        score++;
    }

    public void collideStarmanMonster() {
        for (Monster monster : monsters) {
            if (starman.getPosition().equals(monster.getPosition())) getStarman().hit(monster.getDamage());
        }
    }

    public void collideStarmanStar() {
        if (starman.getPosition().equals(star.getPosition())) {
            setStar(null);
            killGuardians();
            point();
        }
    }

    public void collideStarmanHeart() {
        Iterator<Heart> iterator = hearts.iterator();
        while (iterator.hasNext()) {
            Heart heart = iterator.next();
            if (heart.getPosition().equals(starman.getPosition())) {
                iterator.remove();
                starman.hpUp();
            }
        }
    }

    public void collideBulletsMonsters() {
        Iterator<Bullet> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Bullet bullet = bulletIterator.next();
            Iterator<Monster> monsterIterator = monsters.iterator();
            while (monsterIterator.hasNext()) {
                Monster monster = monsterIterator.next();
                if (bullet.getPosition().equals(monster.getPosition())) {
                    monster.hit();
                    if (monster.dead()) monsterIterator.remove();
                    bulletIterator.remove();
                    break;
                }
            }
        }
    }

    public void collideBulletsWalls() {
        Iterator<Bullet> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Bullet bullet = bulletIterator.next();
            for (Wall wall : walls) {
                if (bullet.getPosition() == wall.getPosition()) {
                    bulletIterator.remove();
                    break;
                }
            }
        }
    }
}