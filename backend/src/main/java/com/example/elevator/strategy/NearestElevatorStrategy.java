
package com.example.elevator.strategy;

import com.example.elevator.domain.Direction;
import com.example.elevator.domain.Elevator;
import com.example.elevator.domain.ElevatorRequest;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class NearestElevatorStrategy
        implements ElevatorSelectionStrategy {

    @Override
    public Optional<Elevator> selectElevator(
            ElevatorRequest request,
            List<Elevator> elevators
    ) {
        return elevators.stream()
                .filter(elevator -> isEligible(elevator, request))
                .min(Comparator
                        .<Elevator>comparingInt(elevator ->
                                Math.abs(elevator.getCurrentFloor() - request.floor()))
                        .thenComparingInt(Elevator::getId));
    }

    private boolean isEligible(
            Elevator elevator,
            ElevatorRequest request
    ) {
        if (elevator.getDirection() == Direction.IDLE) {
            return true;
        }

        if (elevator.getDirection() == Direction.UP) {
            return request.direction() == Direction.UP
                    && request.floor() > elevator.getCurrentFloor();
        }

        return request.direction() == Direction.DOWN
                && request.floor() < elevator.getCurrentFloor();
    }
}
