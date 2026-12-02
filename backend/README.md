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

It selects the nearest eligible elevator. An idle elevator is always eligible. A moving elevator can accept requests located ahead of it in its current direction, regardless of the requested passenger direction.

Requests located behind a moving elevator are not assigned immediately. If no elevator is eligible, the request is stored and reconsidered during subsequent simulation steps.

The default movement strategy is `ScanMovementStrategy`.

The elevator continues in its current direction and serves scheduled stops along the way before reversing direction. When idle, it selects the nearest pending stop.

Both elevator selection and movement algorithms are defined through separate strategy interfaces, allowing their implementations to be replaced independently.

## Simulation

The system uses deterministic simulation through explicit `step()` calls.

Each call:
1. Advances every elevator by at most one floor.
2. Processes pending requests and attempts to assign them to eligible elevators.

No threads, timers, or asynchronous execution are used.

## Assumptions and limitations

- Floor numbers are integers.
- Elevator movement is simulated one floor per step.
- Duplicate stops are ignored.
- Requests outside the building range are rejected.
- Requests to move UP from the top floor or DOWN from the bottom floor are rejected.
- Elevator selection and movement algorithms can be replaced independently.
- All elevators in a building share the same movement strategy.
- The system is an in-memory simulation and does not include persistence or external interfaces.

## AI-assisted development

AI tools were used throughout the development process as engineering assistants rather than as a way to generate the entire solution in one step.

### Initial design and planning

I started by discussing the assignment with ChatGPT to develop an initial system outline, identify the main domain components, and explore possible architectural approaches. This helped establish a starting point before implementation.

### Incremental implementation

I then used Codex CLI to help create the initial project structure and implement individual components.

The implementation was developed incrementally. I worked on one part of the system at a time, reviewed the generated code, checked it against the assignment requirements, and adjusted the design whenever necessary.

I deliberately avoided asking AI to generate the complete application in a single prompt. Instead, I used focused tasks and follow-up discussions to understand the proposed changes and maintain control over the architecture and implementation.

### Review, testing, and problem solving

AI suggestions were treated as proposals rather than automatically correct solutions. I reviewed the code, ran unit and integration tests, and investigated unexpected results.

One example involved the elevator scheduling logic. The initial implementation rejected requests from floors ahead of a moving elevator when passengers wanted to travel in the opposite direction. After reviewing this behaviour, I identified that the restriction was unnecessarily strict. An elevator moving upwards should be able to accept a request from a higher floor even when the passenger wants to travel downwards. I refined the elevator selection strategy and added integration test coverage for this scenario.

I also used AI to discuss edge cases, evaluate design trade-offs, and improve test scenarios. Implementation decisions and code changes were reviewed against the assignment requirements.

### Tools

- **ChatGPT (GPT-6)** – initial design discussions, architectural reasoning, and problem analysis.
- **Codex CLI** – assistance with project scaffolding and incremental implementation.
- **Maven and JUnit 5** – building the project and verifying the implementation through automated tests.

The goal was to use AI to accelerate development while maintaining ownership of the design, understanding of the code, and responsibility for the final result.