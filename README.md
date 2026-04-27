# Clinic Appointment & Notification API

Java 17 + Spring Boot 3.x + MongoDB REST API for managing Patients, Practitioners, Appointments and Notifications.

## Requirements
- Java 17+
- Docker Desktop (for Mongo) or a local MongoDB install

## Run MongoDB (Docker)

```bash
docker compose up -d
```

The API defaults to `mongodb://localhost:27017/clinic` (configurable via `MONGODB_URI`).

## Run the API

```bash
./mvnw spring-boot:run
```

- Base URL: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui`

## Design pattern used (Strategy + Factory)
- **Strategy**: `NotificationStrategy` with implementations `EmailNotificationStrategy`, `SmsNotificationStrategy`, `ConsoleNotificationStrategy`.
- **Factory**: `NotificationStrategyFactory` selects a strategy based on `NotificationChannel`.

### How channel is chosen
To keep the domain aligned with the assessment’s minimum fields (no explicit “preferred channel”), the API derives the channel:
- If patient has `contact.email` -> EMAIL
- Else if patient has `contact.phone` -> SMS
- Else -> CONSOLE

This demonstrates polymorphism (different strategy behavior per channel) while keeping controllers/services clean.

## Assumptions & trade-offs
- **Time zone**: `GET /api/appointments` uses `date=YYYY-MM-DD` interpreted as a UTC day boundary.
- **References**: appointment creation validates that `patientId` and `practitionerId` exist.
- **Completed immutability**: not enforced (only the spec-mandatory cancel rule is enforced).

## Endpoints

### Patients
- `POST /api/patients` create
- `GET /api/patients/{id}` get by id
- `GET /api/patients?nationalId=...` search by national id
- `GET /api/patients?name=...` search by name

Example create:

```json
{
  "nationalId": "991234567V",
  "person": {
    "fullName": "Jane Doe",
    "dateOfBirth": "1990-01-01",
    "contact": { "email": "jane@example.com", "phone": "+94770000000" }
  }
}
```

### Practitioners
- `POST /api/practitioners` create
- `GET /api/practitioners/{id}` get by id
- `GET /api/practitioners` list

Example create (date of birth is optional for practitioners):

```json
{
  "registrationNo": "SLMC-0001",
  "specialty": "General",
  "person": {
    "fullName": "Dr. Smith",
    "contact": { "email": "dr.smith@example.com", "phone": "+94771111111" }
  }
}
```

### Appointments
- `POST /api/appointments` create (**conflict rule enforced**)
- `GET /api/appointments/{id}` get by id
- `GET /api/appointments?practitionerId=...&date=YYYY-MM-DD&page=0&size=10` list (filter + pagination)
- `PATCH /api/appointments/{id}/cancel` cancel (only if status is `BOOKED`)
- `PATCH /api/appointments/{id}` update notes (body `{ "notes": "..." }`)

Example create appointment:

```json
{
  "patientId": "<patientId>",
  "practitionerId": "<practitionerId>",
  "startTime": "2026-04-27T10:00:00Z",
  "endTime": "2026-04-27T10:30:00Z",
  "notes": "Initial consult"
}
```

## Error format

```json
{
  "timestamp": "2026-04-24T10:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": [
    "fullName must be at least 3 characters",
    "endTime must be after startTime"
  ],
  "path": "/api/appointments"
}
```

## Tests

```bash
./mvnw test
```

## Postman
Import [`API.postman_collection.json`](API.postman_collection.json).

Environment variable suggestion:
- `baseUrl = http://localhost:8080`
- `swagger-ui = http://localhost:8080/swagger-ui/index.html#/`
