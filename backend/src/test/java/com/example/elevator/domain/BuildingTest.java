
package com.example.elevator.domain;

import com.example.elevator.scheduler.Scheduler;
import com.example.elevator.strategy.NearestElevatorStrategy;
import com.example.elevator.strategy.ScanMovementStrategy;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuildingTest {

    private Building createBuilding() {
        Elevator elevator = new Elevator(1, 0);
        List<Elevator> elevators = List.of(elevator);

        return new Building(
                0,
                10,
                elevators,
                new Scheduler(elevators, new NearestElevatorStrategy()),
                new ScanMovementStrategy()
        );
    }

    @Test
    void shouldCreateBuildingWithValidConfiguration() {
        Building building = createBuilding();

        assertEquals(0, building.getMinFloor());
        assertEquals(10, building.getMaxFloor());
        assertEquals(1, building.getElevators().size());
    }

    @Test
    void shouldRejectInvalidFloorRange() {
        Elevator elevator = new Elevator(1, 0);
        List<Elevator> elevators = List.of(elevator);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(
                        10,
                        0,
                        elevators,
                        new Scheduler(elevators, new NearestElevatorStrategy()),
                        new ScanMovementStrategy()
                )
        );
    }

    @Test
    void shouldRejectBuildingWithoutElevators() {
        List<Elevator> elevators = List.of();

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(
                        0,
                        10,
                        elevators,
                        new Scheduler(elevators, new NearestElevatorStrategy()),
                        new ScanMovementStrategy()
                )
        );
    }

    @Test
    void shouldRejectElevatorOutsideBuildingRange() {
        Elevator elevator = new Elevator(1, 15);
        List<Elevator> elevators = List.of(elevator);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(
                        0,
                        10,
                        elevators,
                        new Scheduler(elevators, new NearestElevatorStrategy()),
                        new ScanMovementStrategy()
                )
        );
    }

    @Test
    void shouldRejectDuplicateElevatorIds() {
        Elevator first = new Elevator(1, 0);
        Elevator second = new Elevator(1, 5);
        List<Elevator> elevators = List.of(first, second);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(
                        0,
                        10,
                        elevators,
                        new Scheduler(elevators, new NearestElevatorStrategy()),
                        new ScanMovementStrategy()
                )
        );
    }

    @Test
    void shouldRejectFloorOutsideBuildingRange() {
        Building building = createBuilding();

        assertThrows(
                IllegalArgumentException.class,
                () -> building.validateFloor(11)
        );
    }

    @Test
    void shouldRejectUpRequestFromTopFloor() {
        Building building = createBuilding();

        assertThrows(
                IllegalArgumentException.class,
                () -> building.requestElevator(10, Direction.UP)
        );
    }

    @Test
    void shouldRejectDownRequestFromBottomFloor() {
        Building building = createBuilding();

        assertThrows(
                IllegalArgumentException.class,
                () -> building.requestElevator(0, Direction.DOWN)
        );
    }
}
