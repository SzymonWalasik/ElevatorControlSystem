package com.example.elevator.scheduler;
import com.example.elevator.strategy.ScanMovementStrategy;
import com.example.elevator.domain.Direction;
import com.example.elevator.domain.Elevator;
import com.example.elevator.domain.ElevatorRequest;
import com.example.elevator.strategy.NearestElevatorStrategy;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SchedulerTest {

    @Test
    void shouldKeepRequestPendingWhenNoElevatorIsAvailable() {
        // Arrange
        Elevator elevator = new Elevator(1, 5);
        elevator.addStop(8);

        // Move elevator one step to establish UP direction
        elevator.step(new ScanMovementStrategy());

        List<Elevator> elevators = List.of(elevator);

        Scheduler scheduler = new Scheduler(
                elevators,
                new NearestElevatorStrategy()
        );

        ElevatorRequest request = new ElevatorRequest(2, Direction.DOWN);

        // Act
        scheduler.submitRequest(request);

        // Assert
        assertEquals(1, scheduler.getPendingRequests().size());
        assertEquals(request, scheduler.getPendingRequests().get(0));
        assertEquals(List.of(8), elevator.getStops());
    }

    @Test
    void shouldAssignPendingRequestWhenElevatorBecomesAvailable() {
        Elevator elevator = new Elevator(1, 5);
        elevator.addStop(8);

        ScanMovementStrategy movementStrategy = new ScanMovementStrategy();

        // Move elevator up
        elevator.step(movementStrategy);

        List<Elevator> elevators = List.of(elevator);
        Scheduler scheduler = new Scheduler(
                elevators,
                new NearestElevatorStrategy()
        );

        // This request cannot be assigned while elevator is moving up
        ElevatorRequest request = new ElevatorRequest(2, Direction.DOWN);
        scheduler.submitRequest(request);

        assertEquals(1, scheduler.getPendingRequests().size());

        // Elevator reaches floor 8 and becomes idle
        elevator.step(movementStrategy);
        elevator.step(movementStrategy);

        assertEquals(Direction.IDLE, elevator.getDirection());

        // Scheduler retries pending requests
        scheduler.processPendingRequests();

        assertTrue(scheduler.getPendingRequests().isEmpty());
        assertTrue(elevator.getStops().contains(2));
    }
}
