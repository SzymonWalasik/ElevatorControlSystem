
package com.example.elevator.strategy;

import com.example.elevator.domain.Direction;
import com.example.elevator.domain.Elevator;
import com.example.elevator.domain.ElevatorRequest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NearestElevatorStrategyTest {

    private final NearestElevatorStrategy strategy =
            new NearestElevatorStrategy();

    @Test
    void shouldSelectNearestIdleElevator() {
        Elevator elevator1 = new Elevator(1, 2);
        Elevator elevator2 = new Elevator(2, 8);

        ElevatorRequest request = new ElevatorRequest(3, Direction.UP);

        var result = strategy.selectElevator(
                request,
                List.of(elevator1, elevator2)
        );

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldSelectElevatorMovingInSameDirection() {
        Elevator elevator = new Elevator(1, 3);
        elevator.addStop(8);
        elevator.step(new ScanMovementStrategy());

        ElevatorRequest request = new ElevatorRequest(5, Direction.UP);

        var result = strategy.selectElevator(
                request,
                List.of(elevator)
        );

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }

    @Test
    void shouldRejectElevatorMovingInOppositeDirection() {
        Elevator elevator = new Elevator(1, 3);
        elevator.addStop(8);
        elevator.step(new ScanMovementStrategy());

        ElevatorRequest request = new ElevatorRequest(2, Direction.DOWN);

        var result = strategy.selectElevator(
                request,
                List.of(elevator)
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldSelectElevatorWithLowerIdWhenDistancesAreEqual() {
        Elevator elevator1 = new Elevator(2, 3);
        Elevator elevator2 = new Elevator(1, 7);

        ElevatorRequest request = new ElevatorRequest(5, Direction.UP);

        var result = strategy.selectElevator(
                request,
                List.of(elevator1, elevator2)
        );

        assertTrue(result.isPresent());
        assertEquals(1, result.get().getId());
    }
}
