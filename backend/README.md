# Elevator Control System

## Overview

An object-oriented elevator control system implemented in Java.

The system supports multiple elevators, floor requests, destination stops, elevator scheduling, and deterministic simulation through explicit `step()` calls.

The application runs entirely in memory. It does not use a UI, database, network communication, or background threads.

## Requirements

- Java 17
- Maven 3.8+

## Build and test

Run all tests from the `backend` directory:

```bash
mvn clean test
```

## Architecture

The application is divided into the following components:

- **Building** – represents the building, validates floor requests, and coordinates simulation steps.
- **Elevator** – maintains its current floor, direction, and pending stops.
- **Scheduler** – receives requests, assigns elevators, and manages pending requests.
- **ElevatorSelectionStrategy** – defines how an elevator is selected for a floor request.
- **MovementStrategy** – defines how an elevator chooses its next stop.
- **ElevatorRequest** – represents a floor request with a floor number and direction.
- **Direction** – represents UP, DOWN, and IDLE states.

## Scheduling and movement

The default elevator selection strategy is `NearestElevatorStrategy`.

It selects the nearest eligible elevator. An idle elevator is always eligible, while a moving elevator can accept requests in its current direction if the requested floor is ahead of it.

If no elevator is eligible, the request is stored and reconsidered during subsequent simulation steps.

The default movement strategy is `ScanMovementStrategy`.

The elevator continues in its current direction and serves stops along the way before reversing direction. When idle, it selects the nearest pending stop.

## Simulation

The system uses deterministic simulation through explicit `step()` calls.

Each call advances every elevator by one floor at most and processes pending requests. No threads, timers, or asynchronous execution are used.

## Assumptions and limitations

- Floor numbers are integers.
- Elevator movement is simulated one floor per step.
- Duplicate stops are ignored.
- Requests outside the building range are rejected.
- Requests to move UP from the top floor or DOWN from the bottom floor are rejected.
- Elevator selection and movement algorithms can be replaced independently.
- The system is an in-memory simulation and does not include persistence or external interfaces.

## AI-assisted development

An AI assistant was used as a development collaborator.

It helped discuss architecture, evaluate design decisions, identify edge cases, and review test scenarios.

Implementation decisions, code changes, and test results were reviewed during development. The developer remains responsible for understanding and explaining the final solution.