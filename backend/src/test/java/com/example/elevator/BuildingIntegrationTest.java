
package com.example.elevator;

import com.example.elevator.domain.Building;
import com.example.elevator.domain.Direction;
import com.example.elevator.domain.Elevator;
import com.example.elevator.scheduler.Scheduler;
import com.example.elevator.strategy.NearestElevatorStrategy;
import com.example.elevator.strategy.ScanMovementStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuildingIntegrationTest {

    @Test
    void shouldAssignElevatorAndMoveItToRequestedFloor() {
        // Arrange
        Elevator elevator = new Elevator(1, 0);
        List<Elevator> elevators = List.of(elevator);

        Scheduler scheduler = new Scheduler(
                elevators,
                new NearestElevatorStrategy()
        );

        Building building = new Building(
                0,
                10,
                elevators,
                scheduler,
                new ScanMovementStrategy()
        );

        // Act
        building.requestElevator(3, Direction.UP);

        building.step();
        building.step();
        building.step();

        // Assert
        assertEquals(3, elevator.getCurrentFloor());
        assertEquals(Direction.IDLE, elevator.getDirection());
        assertTrue(elevator.getStops().isEmpty());
    }

    @Test
    void shouldAssignCallToNearestElevator() {
        // Given
        Elevator elevatorA = new Elevator(1, 2);
        Elevator elevatorB = new Elevator(2, 8);

        List<Elevator> elevators = List.of(elevatorA, elevatorB);

        Scheduler scheduler = new Scheduler(
                elevators,
                new NearestElevatorStrategy()
        );

        Building building = new Building(
                1,
                10,
                elevators,
                scheduler,
                new ScanMovementStrategy()
        );

        // When
        building.requestElevator(3, Direction.UP);

        // Then
        assertEquals(List.of(3), elevatorA.getStops());
        assertTrue(elevatorB.getStops().isEmpty());
    }

    @Test
    void shouldServeMultipleRequestsInScanOrder() {
        // Given
        Elevator elevator = new Elevator(1, 5);
        List<Elevator> elevators = List.of(elevator);

        Scheduler scheduler = new Scheduler(
                elevators,
                new NearestElevatorStrategy()
        );

        Building building = new Building(
                1,
                10,
                elevators,
                scheduler,
                new ScanMovementStrategy()
        );

        // When
        building.requestElevator(8, Direction.UP);

        building.step(); // 5 -> 6

        building.requestElevator(10, Direction.DOWN);
        building.requestElevator(3, Direction.DOWN);

        // Both requests are handled differently:
        // floor 10 is ahead, floor 3 is behind the elevator
        assertEquals(List.of(8, 10), elevator.getStops());
        assertEquals(1, scheduler.getPendingRequests().size());

        // Move to floor 10
        for (int i = 0; i < 4; i++) {
            building.step();
        }

        // The elevator has reached floor 10 and reversed direction.
        // The pending request for floor 3 can now be assigned.
        assertTrue(scheduler.getPendingRequests().isEmpty());
        assertEquals(List.of(3), elevator.getStops());

        // Move down to floor 3
        for (int i = 0; i < 7; i++) {
            building.step();
        }

        // Then
        assertEquals(3, elevator.getCurrentFloor());
        assertEquals(Direction.IDLE, elevator.getDirection());
        assertTrue(elevator.getStops().isEmpty());
    }
}
