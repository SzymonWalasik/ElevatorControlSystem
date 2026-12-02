
package com.example.elevator.strategy;

import com.example.elevator.domain.Direction;

import java.util.Comparator;
import java.util.List;

public class ScanMovementStrategy implements MovementStrategy {

    @Override
    public Integer getNextStop(
            int currentFloor,
            Direction direction,
            List<Integer> stops
    ) {
        if (stops.isEmpty()) {
            return null;
        }

        if (direction == Direction.IDLE) {
            return stops.stream()
                    .min(Comparator.comparingInt(
                            floor -> Math.abs(floor - currentFloor)
                    ))
                    .orElse(null);
        }

        if (direction == Direction.UP) {
            return stops.stream()
                    .filter(floor -> floor > currentFloor)
                    .min(Integer::compareTo)
                    .orElseGet(() -> stops.stream()
                            .filter(floor -> floor < currentFloor)
                            .max(Integer::compareTo)
                            .orElse(null));
        }

        return stops.stream()
                .filter(floor -> floor < currentFloor)
                .max(Integer::compareTo)
                .orElseGet(() -> stops.stream()
                        .filter(floor -> floor > currentFloor)
                        .min(Integer::compareTo)
                        .orElse(null));
    }
}
