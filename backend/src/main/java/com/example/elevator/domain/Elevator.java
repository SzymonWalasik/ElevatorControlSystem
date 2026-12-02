
package com.example.elevator.domain;

import com.example.elevator.strategy.MovementStrategy;

import java.util.ArrayList;
import java.util.List;

public class Elevator {

    private final int id;
    private int currentFloor;
    private Direction direction;
    private final List<Integer> stops;

    public Elevator(int id, int initialFloor) {
        this.id = id;
        this.currentFloor = initialFloor;
        this.direction = Direction.IDLE;
        this.stops = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public List<Integer> getStops() {
        return List.copyOf(stops);
    }

    public void addStop(int floor) {
        if (floor != currentFloor && !stops.contains(floor)) {
            stops.add(floor);
        }
    }

    public void step(MovementStrategy strategy) {
        Integer nextStop = strategy.getNextStop(
                currentFloor,
                direction,
                stops
        );

        if (nextStop == null) {
            direction = Direction.IDLE;
            return;
        }

        if (nextStop > currentFloor) {
            direction = Direction.UP;
            currentFloor++;
        } else if (nextStop < currentFloor) {
            direction = Direction.DOWN;
            currentFloor--;
        }

        if (currentFloor == nextStop) {
            stops.remove(Integer.valueOf(currentFloor));

            if (stops.isEmpty()) {
                direction = Direction.IDLE;
            } else {
                Integer followingStop = strategy.getNextStop(
                        currentFloor,
                        direction,
                        stops
                );

                if (followingStop != null) {
                    if (followingStop > currentFloor) {
                        direction = Direction.UP;
                    } else if (followingStop < currentFloor) {
                        direction = Direction.DOWN;
                    }
                }
            }
        }
    }
}
