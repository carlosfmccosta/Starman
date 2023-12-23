package com.aor.starman.states;

import com.aor.starman.model.Position;
import com.aor.starman.model.game.arena.Arena;
import com.aor.starman.model.game.elements.Monster;
import com.aor.starman.model.game.elements.Starman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class FollowStarmanStateTest {
    private FollowStarmanState state;
    private Arena arena;
    private Monster monster;
    private Starman starman;

    @BeforeEach
    void setUp() {
        state = new FollowStarmanState();
        arena = Mockito.mock(Arena.class);
        monster = Mockito.mock(Monster.class);
        starman = Mockito.mock(Starman.class);

        // Stubbing methods for monster and starman
        when(monster.getPosition()).thenReturn(new Position(3, 3)); // Monster position at (3, 3)
        when(arena.getStarman()).thenReturn(starman);
        when(arena.isValidMonsterMove(any())).thenReturn(true); // Stubbing for valid move
    }

    @Test
    void testMoveRight() {
        when(starman.getPosition()).thenReturn(new Position(6, 6));

        state.move(monster, arena);

        // Verify that monster attempts to move right towards the starman
        verify(monster, times(1)).setPosition(new Position(4, 3));
    }

    @Test
    void testMoveLeft() {
        when(starman.getPosition()).thenReturn(new Position(1, 1)); // Starman position at (1, 1)

        state.move(monster, arena);

        // Verify that monster attempts to move left towards the starman
        verify(monster, times(1)).setPosition(new Position(2, 3));
    }

    @Test
    void testMoveUp() {
        when(starman.getPosition()).thenReturn(new Position(3, 1)); // Starman position at (3, 1)

        state.move(monster, arena);

        // Verify that monster attempts to move up towards the starman
        verify(monster, times(1)).setPosition(new Position(3, 2));
    }

    @Test
    void testMoveDown() {
        when(starman.getPosition()).thenReturn(new Position(3, 6)); // Starman position at (3, 6)

        state.move(monster, arena);

        // Verify that monster attempts to move down towards the starman
        verify(monster, times(1)).setPosition(new Position(3, 4));
    }
}
