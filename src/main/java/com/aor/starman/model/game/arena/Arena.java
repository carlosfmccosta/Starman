package com.aor.starman.model.game.arena;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.elements.*;

import java.util.*;

public class Arena {

    private final int width;
    private final int height;

    private Starman starman;

    private List<Wall> walls = new ArrayList<>();

    private Bullet bullet;

    private List<Monster> monsters = new ArrayList<>();

    private Star star;

    private List<Heart> hearts = new ArrayList<>();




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

    public boolean isStar(Position position) {
        return (star.getPosition().equals(position));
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

    public void spawnMonster(Monster monster) {
        if (isEmpty(monster.getPosition()) && isWithinBoundaries(monster.getPosition()) && monsterHere(monster.getPosition()) == null) {
            monsters.add(monster);
        }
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


    public void bulletMoveUp() {
        //Um passo no movimento da bala, se esta for disparada para cima
        if (isEmpty(bullet.getPosition())) {
            bullet.setPosition(bullet.getPosition().getUp());
            if (monsterHere(bullet.getPosition()) != null) {
                monsterHere(bullet.getPosition()).hit();
                setBullet(null);
            }
        }

        else setBullet(null);
    }

    public void bulletMoveDown() {
        //Um passo no movimento da bala, se esta for disparada para baixo
        if (isEmpty(bullet.getPosition())) {
            bullet.setPosition(bullet.getPosition().getDown());
            if (monsterHere(bullet.getPosition()) != null) {
                monsterHere(bullet.getPosition()).hit();
                setBullet(null);
            }
        }

        else setBullet(null);
    }

    public void bulletMoveRight() {
        //Um passo no movimento da bala, se esta for disparada para a direita
        if (isEmpty(bullet.getPosition())) {
            bullet.setPosition(bullet.getPosition().getRight());
            if (monsterHere(bullet.getPosition()) != null) {
                monsterHere(bullet.getPosition()).hit();
                setBullet(null);
            }
        }

        else setBullet(null);
    }

    public void bulletMoveLeft() {
        //Um passo no movimento da bala, se esta for disparada para a esquerda
        if (isEmpty(bullet.getPosition())) {
            bullet.setPosition(bullet.getPosition().getLeft());
            if (monsterHere(bullet.getPosition()) != null) {
                monsterHere(bullet.getPosition()).hit();
                setBullet(null);
            }
        }

        else setBullet(null);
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
        //Itera-se pela lista de monstros, para movimentar todos
        Iterator<Monster> iterator = monsters.iterator();
        while (iterator.hasNext()) {
            Monster monster = iterator.next();

            //Hunters seguem sempre o starman. Guardians seguem-no se este se aproximar.
            if (monster instanceof Hunter || (monster instanceof Guardian && monster.getPosition().distance(starman.getPosition()) <= 5)) {
                //Ao seguir, o monstro movimenta-se de modo a diminuir a distância no eixo em que se encontra mais longe do starman, isto é, se a distância horizontal entre eles for maior que a distância vertical, o monstro aproxima-se na horizontal. O mesmo decorre caso contrário. No entanto, se este movimento for inválido, o monstro segue na direção do outro eixo (caso haja distância)
                //O monstro não se pode deslocar para um local com parede ou para um local que já tenha um monstro
                if (monster.getPosition().distanceX(starman.getPosition()) >= monster.getPosition().distanceY(starman.getPosition()) && starman.getPosition().getX() > monster.getPosition().getX() && isEmpty(monster.getPosition().getRight()) && monsterHere(monster.getPosition().getRight()) == null && isWithinBoundaries(monster.getPosition().getRight())) monster.setPosition(monster.getPosition().getRight());
                else if (monster.getPosition().distanceX(starman.getPosition()) >= monster.getPosition().distanceY(starman.getPosition()) && starman.getPosition().getX() < monster.getPosition().getX() && isEmpty(monster.getPosition().getLeft()) && monsterHere(monster.getPosition().getLeft()) == null  && isWithinBoundaries(monster.getPosition().getLeft())) monster.setPosition(monster.getPosition().getLeft());
                else if (monster.getPosition().distanceX(starman.getPosition()) < monster.getPosition().distanceY(starman.getPosition()) && starman.getPosition().getY() > monster.getPosition().getY() && isEmpty(monster.getPosition().getDown()) && monsterHere(monster.getPosition().getDown()) == null && isWithinBoundaries(monster.getPosition().getDown())) monster.setPosition(monster.getPosition().getDown());
                else if (monster.getPosition().distanceX(starman.getPosition()) < monster.getPosition().distanceY(starman.getPosition()) && starman.getPosition().getY() < monster.getPosition().getY() && isEmpty(monster.getPosition().getUp()) && monsterHere(monster.getPosition().getUp()) == null  && isWithinBoundaries(monster.getPosition().getUp())) monster.setPosition(monster.getPosition().getUp());
            }

            //Guardians, quando starman não está próximo mas a estrela está, movimentam-se aleatoriamente perto da estrela
            //O monstro não se pode deslocar para um local com parede, para um local que já tenha um monstro ou para o local da estrela
            else if (monster.getPosition().distance(star.getPosition()) <= 5){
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
                    if (position.distance(star.getPosition()) <= 5 && position != star.getPosition() && isEmpty(position) && isWithinBoundaries(position) && monsterHere(position) == null) {
                        isValidMove = true;
                    }
                }

                monster.setPosition(position);

            }


            //Por fim, Guardians longe de starman e longe da estrela (algo que aconteceria se, por exemplo, tivessem seguido starman para longe da estrela e este tivesse fugido), movem-se de modo a aproximarem-se da estrela, até ao raio no qual se movem aleatoriamente.
            else {
                if (monster.getPosition().distanceX(star.getPosition()) >= monster.getPosition().distanceY(star.getPosition()) && star.getPosition().getX() > monster.getPosition().getX() && isEmpty(monster.getPosition().getRight()) && monsterHere(monster.getPosition().getRight()) == null && isWithinBoundaries(monster.getPosition().getRight())) monster.setPosition(monster.getPosition().getRight());
                else if (monster.getPosition().distanceX(star.getPosition()) >= monster.getPosition().distanceY(star.getPosition()) && star.getPosition().getX() < monster.getPosition().getX() && isEmpty(monster.getPosition().getLeft()) && monsterHere(monster.getPosition().getLeft()) == null  && isWithinBoundaries(monster.getPosition().getLeft())) monster.setPosition(monster.getPosition().getLeft());
                else if (monster.getPosition().distanceX(star.getPosition()) < monster.getPosition().distanceY(star.getPosition()) && star.getPosition().getY() > monster.getPosition().getY() && isEmpty(monster.getPosition().getDown()) && monsterHere(monster.getPosition().getDown()) == null && isWithinBoundaries(monster.getPosition().getDown())) monster.setPosition(monster.getPosition().getDown());
                else if (monster.getPosition().distanceX(star.getPosition()) < monster.getPosition().distanceY(star.getPosition()) && star.getPosition().getY() < monster.getPosition().getY() && isEmpty(monster.getPosition().getUp()) && monsterHere(monster.getPosition().getUp()) == null  && isWithinBoundaries(monster.getPosition().getUp())) monster.setPosition(monster.getPosition().getUp());
            }
        }
    }
}