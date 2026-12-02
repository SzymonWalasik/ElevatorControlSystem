
package com.example.elevator.strategy;

import com.example.elevator.domain.Elevator;
import com.example.elevator.domain.ElevatorRequest;

import java.util.List;
import java.util.Optional;

public interface ElevatorSelectionStrategy {

    Optional<Elevator> selectElevator(
            ElevatorRequest request,
            List<Elevator> elevators
    );
}
