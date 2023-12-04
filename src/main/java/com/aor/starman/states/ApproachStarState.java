package com.aor.starman.states;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Star;

public class ApproachStarState implements MonsterState {

    @Override
    public void move(Monster monster, Arena arena) {
        //Ao se aproximarem da estrela, os monstros priorizam diminuur a distância no eixo em que se encontram mais distantes.
        Star star = arena.getStar();

        int dx = monster.getPosition().distanceX(star.getPosition());
        int dy = monster.getPosition().distanceY(star.getPosition());

        if (dx >= dy) {
            if (star.getPosition().getX() > monster.getPosition().getX() && arena.isValidMonsterMove(monster.getPosition().getRight())) {
                monster.setPosition(monster.getPosition().getRight());
            } else if (star.getPosition().getX() < monster.getPosition().getX() && arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                monster.setPosition(monster.getPosition().getLeft());
            }
        } else {
            if (star.getPosition().getY() > monster.getPosition().getY() && arena.isValidMonsterMove(monster.getPosition().getDown())) {
                monster.setPosition(monster.getPosition().getDown());
            } else if (star.getPosition().getY() < monster.getPosition().getY() && arena.isValidMonsterMove(monster.getPosition().getUp())) {
                monster.setPosition(monster.getPosition().getUp());
            }
        }
    }
}

