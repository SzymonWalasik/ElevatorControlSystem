
package com.example.elevator.scheduler;

import com.example.elevator.domain.Elevator;
import com.example.elevator.domain.ElevatorRequest;
import com.example.elevator.strategy.ElevatorSelectionStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Scheduler {

    private final List<Elevator> elevators;
    private final ElevatorSelectionStrategy selectionStrategy;
    private final List<ElevatorRequest> pendingRequests;

    public Scheduler(
            List<Elevator> elevators,
            ElevatorSelectionStrategy selectionStrategy
    ) {
        if (elevators == null) {
            throw new IllegalArgumentException(
                    "Elevators cannot be null"
            );
        }

        if (selectionStrategy == null) {
            throw new IllegalArgumentException(
                    "Selection strategy cannot be null"
            );
        }

        this.elevators = List.copyOf(elevators);
        this.selectionStrategy = selectionStrategy;
        this.pendingRequests = new ArrayList<>();
    }

    public void submitRequest(ElevatorRequest request) {
        if (request == null) {
            throw new IllegalArgumentException(
                    "Request cannot be null"
            );
        }

        Optional<Elevator> selectedElevator =
                selectionStrategy.selectElevator(request, elevators);

        if (selectedElevator.isPresent()) {
            selectedElevator.get().addStop(request.floor());
        } else {
            pendingRequests.add(request);
        }
    }

    public void processPendingRequests() {
        List<ElevatorRequest> assignedRequests = new ArrayList<>();

        for (ElevatorRequest request : pendingRequests) {
            Optional<Elevator> selectedElevator =
                    selectionStrategy.selectElevator(request, elevators);

            if (selectedElevator.isPresent()) {
                selectedElevator.get().addStop(request.floor());
                assignedRequests.add(request);
            }
        }

        pendingRequests.removeAll(assignedRequests);
    }

    public List<ElevatorRequest> getPendingRequests() {
        return List.copyOf(pendingRequests);
    }
}
