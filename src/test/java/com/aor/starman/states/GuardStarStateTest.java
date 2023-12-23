package com.aor.starman.states;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Star;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class GuardStarStateTest {
    private GuardStarState state;
    private Arena arena;
    private Monster monster;
    private Star star;

    @BeforeEach
    void setUp() {
        state = new GuardStarState();
        arena = Mockito.mock(Arena.class);
        monster = Mockito.mock(Monster.class);
        star = Mockito.mock(Star.class);

        when(monster.getPosition()).thenReturn(new Position(3, 3));
        when(arena.getStar()).thenReturn(star);
        when(star.getPosition()).thenReturn(new Position(6, 6));
        when(arena.isValidMonsterMove(any())).thenReturn(true);
    }

    @Test
    void testMonsterMovesNearStar() {
        Position[] expectedValidMoves = {
                new Position(3, 4), // Down
                new Position(4, 3), // Right
                new Position(2, 3), // Left
                new Position(3, 2)  // Up
        };

        state.move(monster, arena);

        verify(monster, times(1)).setPosition(any(Position.class));
        verify(arena, atLeastOnce()).isValidMonsterMove(any(Position.class));

        ArgumentCaptor<Position> positionCaptor = ArgumentCaptor.forClass(Position.class);
        verify(monster).setPosition(positionCaptor.capture());

        Position actualPosition = positionCaptor.getValue();

        boolean positionMatches = false;
        for (Position expectedMove : expectedValidMoves) {
            if (expectedMove.equals(actualPosition)) {
                positionMatches = true;
                break;
            }
        }

        assert(positionMatches);
    }
}
