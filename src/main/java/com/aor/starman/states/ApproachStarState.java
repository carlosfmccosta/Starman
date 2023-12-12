package com.aor.starman.states;

import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Star;

public class ApproachStarState implements MonsterState {

    @Override
    public void move(Monster monster, Arena arena) {
        // Prioritize decreasing distance to the star along the X or Y axis where the distance is greater
        Star star = arena.getStar();
        int dx = monster.getPosition().distanceX(star.getPosition());
        int dy = monster.getPosition().distanceY(star.getPosition());

        boolean moved = false;

        if (dx >= dy) {
            // Prioritize movement along the horizontal axis
            if (star.getPosition().getX() > monster.getPosition().getX()) {
                if (arena.isValidMonsterMove(monster.getPosition().getRight())) {
                    monster.setPosition(monster.getPosition().getRight());
                    moved = true;
                }
            } else if (star.getPosition().getX() < monster.getPosition().getX()) {
                if (arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                    monster.setPosition(monster.getPosition().getLeft());
                    moved = true;
                }
            }

            // If unable to move horizontally, attempt movement along the vertical axis
            if (!moved) {
                if (star.getPosition().getY() > monster.getPosition().getY()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getDown())) {
                        monster.setPosition(monster.getPosition().getDown());
                    }
                } else if (star.getPosition().getY() < monster.getPosition().getY()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getUp())) {
                        monster.setPosition(monster.getPosition().getUp());
                    }
                }
            }
        } else {
            // Prioritize movement along the vertical axis
            if (star.getPosition().getY() > monster.getPosition().getY()) {
                if (arena.isValidMonsterMove(monster.getPosition().getDown())) {
                    monster.setPosition(monster.getPosition().getDown());
                    moved = true;
                }
            } else if (star.getPosition().getY() < monster.getPosition().getY()) {
                if (arena.isValidMonsterMove(monster.getPosition().getUp())) {
                    monster.setPosition(monster.getPosition().getUp());
                    moved = true;
                }
            }

            // If unable to move vertically, attempt movement along the horizontal axis
            if (!moved) {
                if (star.getPosition().getX() > monster.getPosition().getX()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getRight())) {
                        monster.setPosition(monster.getPosition().getRight());
                    }
                } else if (star.getPosition().getX() < monster.getPosition().getX()) {
                    if (arena.isValidMonsterMove(monster.getPosition().getLeft())) {
                        monster.setPosition(monster.getPosition().getLeft());
                    }
                }
            }
        }
    }
}
