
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
}
