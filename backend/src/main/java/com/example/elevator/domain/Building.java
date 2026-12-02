
package com.example.elevator.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Building {

    private final int minFloor;
    private final int maxFloor;
    private final List<Elevator> elevators;

    public Building(int minFloor, int maxFloor, List<Elevator> elevators) {
        if (minFloor > maxFloor) {
            throw new IllegalArgumentException(
                    "Minimum floor cannot be greater than maximum floor"
            );
        }

        if (elevators == null || elevators.isEmpty()) {
            throw new IllegalArgumentException(
                    "Building must have at least one elevator"
            );
        }

        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
        this.elevators = List.copyOf(elevators);    // Prevents external modification of the elevator list

        validateElevators();
    }

    public int getMinFloor() {
        return minFloor;
    }

    public int getMaxFloor() {
        return maxFloor;
    }

    public List<Elevator> getElevators() {
        return elevators;
    }

    public void validateFloor(int floor) {
        if (floor < minFloor || floor > maxFloor) {
            throw new IllegalArgumentException(
                    "Floor " + floor + " is outside building range"
            );
        }
    }

    private void validateElevators() {
        Set<Integer> elevatorIds = new HashSet<>();

        for (Elevator elevator : elevators) {
            validateFloor(elevator.getCurrentFloor());

            if (!elevatorIds.add(elevator.getId())) {
                throw new IllegalArgumentException(
                        "Elevator IDs must be unique"
                );
            }
        }
    }
}
