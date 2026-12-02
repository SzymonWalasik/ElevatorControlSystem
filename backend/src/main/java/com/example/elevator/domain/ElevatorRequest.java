
package com.example.elevator.domain;

public record ElevatorRequest(
        int floor,
        Direction direction
) {
}
