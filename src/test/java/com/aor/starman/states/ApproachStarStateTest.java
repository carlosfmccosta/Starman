package com.aor.starman.states;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Star;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ApproachStarStateTest {
    private ApproachStarState state;
    private Arena arena;
    private Monster monster;
    private Star star;

    @BeforeEach
    void setUp() {
        state = new ApproachStarState();
        arena = Mockito.mock(Arena.class);
        monster = Mockito.mock(Monster.class);
        star = Mockito.mock(Star.class);

        when(monster.getPosition()).thenReturn(new Position(3, 3));
        when(arena.getStar()).thenReturn(star);
        when(arena.isValidMonsterMove(any())).thenReturn(true);
    }

    @Test
    void testMoveRight() {
        when(star.getPosition()).thenReturn(new Position(6, 6));

        state.move(monster, arena);

        verify(monster, times(1)).setPosition(new Position(4, 3));
    }

    @Test
    void testMoveLeft() {
        when(star.getPosition()).thenReturn(new Position(1, 1));

        state.move(monster, arena);

        verify(monster, times(1)).setPosition(new Position(2, 3));
    }

    @Test
    void testMoveUp() {
        when(star.getPosition()).thenReturn(new Position(3, 1));

        state.move(monster, arena);

        verify(monster, times(1)).setPosition(new Position(3, 2));
    }

    @Test
    void testMoveDown() {
        when(star.getPosition()).thenReturn(new Position(3, 6));

        state.move(monster, arena);

        verify(monster, times(1)).setPosition(new Position(3, 4));
    }
}
