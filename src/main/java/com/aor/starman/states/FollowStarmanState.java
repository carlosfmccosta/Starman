package com.aor.starman.states;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;

public class FollowStarmanState implements MonsterState{

    @Override
    public void move(Monster monster, Arena arena) {
        // Ao seguir Starman, os monstros priorizam diminuir a distância no eixo em que se encontram mais distantes.
        Starman starman = arena.getStarman();

        int dx = monster.getPosition().distanceX(starman.getPosition());
        int dy = monster.getPosition().distanceY(starman.getPosition());

        boolean moved = false;

        if (dx >= dy) {
            // Priorizar movimento horizontal
            if (starman.getPosition().getX() > monster.getPosition().getX()) {
                if (arena.isValidMonsterMove(monster.getPosition().getRight())) {
                    monster.setPosition(monster.getPosition().getRight());
                    moved = true;
                }
            } else if (starman.getPosition().getX() < monster.getPosition().getX()) {
                if (arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                    monster.setPosition(monster.getPosition().getLeft());
                    moved = true;
                }
            }

            // Se não for possível mover na horizontal, mover na vertical
            if (!moved) {
                if (starman.getPosition().getY() > monster.getPosition().getY()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getDown())) {
                        monster.setPosition(monster.getPosition().getDown());
                    }
                } else if (starman.getPosition().getY() < monster.getPosition().getY()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getUp())) {
                        monster.setPosition(monster.getPosition().getUp());
                    }
                }
            }
        } else {
            // Priorizar movimento vertical
            if (starman.getPosition().getY() > monster.getPosition().getY()) {
                if (arena.isValidMonsterMove(monster.getPosition().getDown())) {
                    monster.setPosition(monster.getPosition().getDown());
                    moved = true;
                }
            } else if (starman.getPosition().getY() < monster.getPosition().getY()) {
                if (arena.isValidMonsterMove(monster.getPosition().getUp())) {
                    monster.setPosition(monster.getPosition().getUp());
                    moved = true;
                }
            }

            // Se não for possível mover na vertical, mover na horizontal
            if (!moved) {
                if (starman.getPosition().getX() > monster.getPosition().getX()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getRight())) {
                        monster.setPosition(monster.getPosition().getRight());
                    }
                } else if (starman.getPosition().getX() < monster.getPosition().getX()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                        monster.setPosition(monster.getPosition().getLeft());
                    }
                }
            }
        }
    }

}
