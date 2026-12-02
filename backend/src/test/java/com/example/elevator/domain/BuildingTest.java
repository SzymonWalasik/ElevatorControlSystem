
package com.example.elevator.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuildingTest {

    @Test
    void shouldCreateBuildingWithValidConfiguration() {
        Elevator elevator = new Elevator(1, 0);

        Building building = new Building(
                0,
                10,
                List.of(elevator)
        );

        assertEquals(0, building.getMinFloor());
        assertEquals(10, building.getMaxFloor());
        assertEquals(1, building.getElevators().size());
    }

    @Test
    void shouldRejectInvalidFloorRange() {
        Elevator elevator = new Elevator(1, 0);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(10, 0, List.of(elevator))
        );
    }

    @Test
    void shouldRejectBuildingWithoutElevators() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(0, 10, List.of())
        );
    }

    @Test
    void shouldRejectElevatorOutsideBuildingRange() {
        Elevator elevator = new Elevator(1, 15);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(0, 10, List.of(elevator))
        );
    }

    @Test
    void shouldRejectDuplicateElevatorIds() {
        Elevator first = new Elevator(1, 0);
        Elevator second = new Elevator(1, 5);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Building(0, 10, List.of(first, second))
        );
    }

    @Test
    void shouldRejectFloorOutsideBuildingRange() {
        Building building = new Building(
                0,
                10,
                List.of(new Elevator(1, 0))
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> building.validateFloor(11)
        );
    }
}
