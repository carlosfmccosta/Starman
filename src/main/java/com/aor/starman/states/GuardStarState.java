package com.aor.starman.states;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Star;

import java.util.Random;

public class GuardStarState implements MonsterState {
    //Ao guardar a estrela, monstros movem-se aleatoriamente perto desta
    @Override
    public void move(Monster monster, Arena arena) {
        Star star = arena.getStar();

        int n;
        Random random = new Random();
        boolean valid = false;
        Position position = null;

        // Loop until a valid move within boundaries is found
        while (!valid) {
            n = random.nextInt(4); // Generates a random number between 0 and 3 (exclusive)

            // Update newX and newY based on the random movement, staying within bounds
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

            // Check if the new position is within the specified boundaries
            if (position.distance(star.getPosition()) <= 5 && arena.isValidMonsterMove(position)) {
                valid = true;
            }
        }

        monster.setPosition(position);

    }
}
