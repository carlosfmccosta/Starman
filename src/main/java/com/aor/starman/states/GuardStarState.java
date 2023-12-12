package com.aor.starman.states;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Star;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GuardStarState implements MonsterState {
    //Ao guardar a estrela, monstros movem-se aleatoriamente perto desta
    @Override
    public void move(Monster monster, Arena arena) {
        Star star = arena.getStar();

        List<Position> invalidMoves = new ArrayList<>();
        boolean moved = false;
        Random random = new Random();
        Position position = null;

        while (invalidMoves.size() < 4 && !moved) {
            int n = random.nextInt(4);

            position = switch (n) {
                case 0 -> // Up
                        monster.getPosition().getUp();
                case 1 -> // Right
                        monster.getPosition().getRight();
                case 2 -> // Down
                        monster.getPosition().getDown();
                case 3 -> // Left
                        monster.getPosition().getLeft();
                default -> position;
            };

            if (position.distance(star.getPosition()) <= 3 && arena.isValidMonsterMove(position)) {
                monster.setPosition(position);
                moved = true;
            }
            else invalidMoves.add(position);
        }
    }
}
