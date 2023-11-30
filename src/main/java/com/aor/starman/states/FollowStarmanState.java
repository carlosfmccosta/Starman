package com.aor.starman.states;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;

public class FollowStarmanState implements MonsterState{

    @Override
    public void move(Monster monster, Arena arena) {
        //Ao seguir Starman, os monstros priorizam diminuir a distância no eixo em que se encontram mais distantes.
        Starman starman = arena.getStarman();

        int dx = monster.getPosition().distanceX(starman.getPosition());
        int dy = monster.getPosition().distanceY(starman.getPosition());

        if (dx >= dy) {
            if (starman.getPosition().getX() > monster.getPosition().getX() && arena.isValidMonsterMove(monster.getPosition().getRight())) {
                monster.getPosition().moveRight();
            }
            else if (starman.getPosition().getX() < monster.getPosition().getX() && arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                monster.getPosition().moveLeft();
            }
        }
        else {
            if (starman.getPosition().getY() > monster.getPosition().getY() && arena.isValidMonsterMove(monster.getPosition().getDown())) {
                monster.getPosition().moveDown();
            }
            else if (starman.getPosition().getY() < monster.getPosition().getY() && arena.isValidMonsterMove(monster.getPosition().getUp())) {
                monster.getPosition().moveUp();
            }
        }
    }
}
