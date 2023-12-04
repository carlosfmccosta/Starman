package com.aor.starman.states;

import com.aor.starman.model.Position;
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

        Position position = null;

        if (dx >= dy) {
            if (starman.getPosition().getX() > monster.getPosition().getX() && arena.isValidMonsterMove(monster.getPosition().getRight())) {
                monster.setPosition(monster.getPosition().getRight());
            }
            else if (starman.getPosition().getX() < monster.getPosition().getX() && arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                monster.setPosition(monster.getPosition().getLeft());
            }
        }
        else {
            if (starman.getPosition().getY() > monster.getPosition().getY() && arena.isValidMonsterMove(monster.getPosition().getDown())) {
                monster.setPosition(monster.getPosition().getDown());
            }
            else if (starman.getPosition().getY() < monster.getPosition().getY() && arena.isValidMonsterMove(monster.getPosition().getUp())) {
                monster.setPosition(monster.getPosition().getUp());
            }
        }
    }
}
