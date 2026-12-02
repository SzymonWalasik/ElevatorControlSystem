package com.example.elevator.domain;
import com.example.elevator.scheduler.Scheduler;
import com.example.elevator.strategy.MovementStrategy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Building {

    private final int minFloor;
    private final int maxFloor;
    private final List<Elevator> elevators;
    private final Scheduler scheduler;
    private final MovementStrategy movementStrategy;

    public Building(
            int minFloor,
            int maxFloor,
            List<Elevator> elevators,
            Scheduler scheduler,
            MovementStrategy movementStrategy
    ) {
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

        if (scheduler == null || movementStrategy == null) {
            throw new IllegalArgumentException(
                    "Scheduler and movement strategy cannot be null"
            );
        }

        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
        this.elevators = List.copyOf(elevators);    // Prevents external modification of the elevator list
        this.scheduler = scheduler;
        this.movementStrategy = movementStrategy;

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

    public void requestElevator(int floor, Direction direction) {
        validateFloor(floor);

        if (direction == null || direction == Direction.IDLE) {
            throw new IllegalArgumentException(
                    "Request direction must be UP or DOWN"
            );
        }

        if (direction == Direction.UP && floor == maxFloor) {
            throw new IllegalArgumentException(
                    "Cannot request UP from the top floor"
            );
        }

        if (direction == Direction.DOWN && floor == minFloor) {
            throw new IllegalArgumentException(
                    "Cannot request DOWN from the bottom floor"
            );
        }

        scheduler.submitRequest(new ElevatorRequest(floor, direction));
    }

    public void step() {
        for (Elevator elevator : elevators) {
            elevator.step(movementStrategy);
        }

        scheduler.processPendingRequests();
    }
}
