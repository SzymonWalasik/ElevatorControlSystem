
package com.example.elevator.strategy;

import com.example.elevator.domain.Direction;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScanMovementStrategyTest {

    private final MovementStrategy strategy = new ScanMovementStrategy();

    @Test
    void shouldReturnNearestStopAboveWhenMovingUp() {
        Integer nextStop = strategy.getNextStop(
                3,
                Direction.UP,
                List.of(5, 7, 2)
        );

        assertEquals(5, nextStop);
    }

    @Test
    void shouldContinueUpBeforeReversingDirection() {
        Integer nextStop = strategy.getNextStop(
                5,
                Direction.UP,
                List.of(7, 2)
        );

        assertEquals(7, nextStop);
    }

    @Test
    void shouldReverseDirectionWhenNoStopsAbove() {
        Integer nextStop = strategy.getNextStop(
                7,
                Direction.UP,
                List.of(2, 4)
        );

        assertEquals(4, nextStop);
    }

    @Test
    void shouldReturnNearestStopBelowWhenMovingDown() {
        Integer nextStop = strategy.getNextStop(
                7,
                Direction.DOWN,
                List.of(5, 2, 9)
        );

        assertEquals(5, nextStop);
    }

    @Test
    void shouldReverseDirectionWhenNoStopsBelow() {
        Integer nextStop = strategy.getNextStop(
                2,
                Direction.DOWN,
                List.of(5, 7)
        );

        assertEquals(5, nextStop);
    }

    @Test
    void shouldReturnNearestStopWhenIdle() {
        Integer nextStop = strategy.getNextStop(
                3,
                Direction.IDLE,
                List.of(7, 2, 5)
        );

        assertEquals(2, nextStop);
    }

    @Test
    void shouldReturnNullWhenThereAreNoStops() {
        Integer nextStop = strategy.getNextStop(
                3,
                Direction.IDLE,
                List.of()
        );

        assertNull(nextStop);
    }
}
