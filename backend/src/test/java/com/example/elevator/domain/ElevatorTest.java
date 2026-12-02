
package com.example.elevator.domain;

import com.example.elevator.strategy.MovementStrategy;
import com.example.elevator.strategy.ScanMovementStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ElevatorTest {

    private final MovementStrategy strategy =
            new ScanMovementStrategy();

    @Test
    void shouldMoveOneFloorUp() {
        Elevator elevator = new Elevator(1, 2);
        elevator.addStop(5);

        elevator.step(strategy);

        assertEquals(3, elevator.getCurrentFloor());
        assertEquals(Direction.UP, elevator.getDirection());
    }

    @Test
    void shouldReachStopAndBecomeIdle() {
        Elevator elevator = new Elevator(1, 2);
        elevator.addStop(3);

        elevator.step(strategy);

        assertEquals(3, elevator.getCurrentFloor());
        assertEquals(Direction.IDLE, elevator.getDirection());
        assertTrue(elevator.getStops().isEmpty());
    }


    @Test
    void shouldContinueInCurrentDirectionBeforeReversing() {
        Elevator elevator = new Elevator(1, 3);

        // First request makes the elevator start moving up
        elevator.addStop(5);
        elevator.step(strategy);

        assertEquals(4, elevator.getCurrentFloor());
        assertEquals(Direction.UP, elevator.getDirection());

        // New requests arrive while the elevator is moving up
        elevator.addStop(7);
        elevator.addStop(2);

        elevator.step(strategy);
        assertEquals(5, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(6, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(7, elevator.getCurrentFloor());

        // Elevator should reverse direction after reaching floor 7
        assertEquals(Direction.DOWN, elevator.getDirection());
        assertEquals(2, elevator.getStops().get(0));
    }


    @Test
    void shouldIgnoreDuplicateStops() {
        Elevator elevator = new Elevator(1, 2);

        elevator.addStop(5);
        elevator.addStop(5);

        assertEquals(1, elevator.getStops().size());
    }

    @Test
    void shouldNotAddCurrentFloorAsStop() {
        Elevator elevator = new Elevator(1, 2);

        elevator.addStop(2);

        assertTrue(elevator.getStops().isEmpty());
    }


    @Test
    void shouldHandleMultipleStopsInScanOrder() {
        Elevator elevator = new Elevator(1, 2);

        // First request starts the elevator moving upwards
        elevator.addStop(5);
        elevator.step(strategy);

        assertEquals(3, elevator.getCurrentFloor());
        assertEquals(Direction.UP, elevator.getDirection());

        // New requests arrive while the elevator is moving up
        elevator.addStop(8);
        elevator.addStop(2);

        // Elevator continues upwards
        elevator.step(strategy);
        assertEquals(4, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(5, elevator.getCurrentFloor());
        assertFalse(elevator.getStops().contains(5));

        elevator.step(strategy);
        assertEquals(6, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(7, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(8, elevator.getCurrentFloor());
        assertFalse(elevator.getStops().contains(8));
        assertEquals(Direction.DOWN, elevator.getDirection());

        // Only after reaching the highest stop does it reverse
        elevator.step(strategy);
        assertEquals(7, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(6, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(5, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(4, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(3, elevator.getCurrentFloor());

        elevator.step(strategy);
        assertEquals(2, elevator.getCurrentFloor());

        assertTrue(elevator.getStops().isEmpty());
        assertEquals(Direction.IDLE, elevator.getDirection());
    }

}
