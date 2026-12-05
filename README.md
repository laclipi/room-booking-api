# Room Booking API

A RESTful API built with Java and Spring Boot to manage meeting room reservations.

## Features

- Create meeting room reservations.
- Retrieve reservations by ID.
- Validate required fields and date ranges.
- Prevent overlapping reservations for the same room.
- Allow consecutive reservations.
- Handle errors with appropriate HTTP status codes.
- Unit tests for core business logic.

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Bean Validation
- Maven
- JUnit 5

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/reservations` | Create a reservation |
| GET | `/api/reservations/{id}` | Retrieve a reservation |

## Example Request

```json
{
  "roomName": "Meeting Room A",
  "reservedBy": "Laura",
  "startDateTime": "2026-12-10T10:00:00",
  "endDateTime": "2026-12-10T11:00:00"
}
```

## HTTP Status Codes

- `201 Created` – Reservation successfully created.
- `200 OK` – Reservation successfully retrieved.
- `400 Bad Request` – Invalid input or date range.
- `404 Not Found` – Reservation does not exist.
- `409 Conflict` – Reservation overlaps with an existing booking.

## Running the Application

```bash
mvnw.cmd spring-boot:run
```

The API will be available at `http://localhost:8080`.

## Running Tests

```bash
mvnw.cmd test
```

## Current Limitations

- Reservations are stored in memory using a Java `HashMap`.
- Data is lost when the application restarts.
- No database, authentication or frontend is included.

This project focuses on REST API development, business logic validation, exception handling and unit testing.