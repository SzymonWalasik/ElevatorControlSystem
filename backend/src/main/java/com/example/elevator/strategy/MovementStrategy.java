
package com.example.elevator.strategy;

import com.example.elevator.domain.Direction;

import java.util.List;

public interface MovementStrategy {

    Integer getNextStop(
            int currentFloor,
            Direction direction,
            List<Integer> stops
    );
}
