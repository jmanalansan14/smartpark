🚗 Parking Management API
A simple Spring Boot project that manages parking lots, vehicles, and parking sessions.
It supports check‑in, check‑out, automatic overstay handling, and basic concurrency protection using optimistic locking.
This project was built as part of a backend engineering exercise.

✨ Features
- Register and fetch vehicles
- Create parking lots and track capacity
- Check in and check out vehicles
- Prevent double parking
- Automatic checkout for vehicles that stay longer than a configurable time
- Optimistic locking to avoid race conditions
- Basic test coverage (unit, integration, concurrency)

⚙️ Tech Stack
- Java 21
- Spring Boot 3
- Spring Security (JWT for authentication)
- Spring Data JPA (H2 for tests)
- Lombok for boilerplate reduction
- Swagger/OpenAPI for API documentation
- Global exception handling with @RestControllerAdvice
- Enums validation
- DTOs
- JUnit 5 + Mockito
- JaCoCo for coverage

🕒 Overstay Scheduler
A simple scheduler runs every minute and checks for vehicles that have stayed longer than the configured limit.
Configuration:
parking:
overstay:
enabled: true
minutes: 15

🧪 Testing
The project includes:
- Unit tests for services
- Integration tests for repositories
- A concurrency test to verify optimistic locking
- Scheduler tests
- JaCoCo coverage report (target/site/jacoco/index.html)
  Run tests:
  mvn clean test

▶️ Running the App
mvn spring-boot:run
or
java -jar target/smartpark-1.0.0-SNAPSHOT.jar

H2 console:
http://localhost:8080/h2-console

🔐 Default Admin Credential
The application loads an initial admin user from data.sql for testing:

Username: admin
Password: password

Note: The password is stored as a BCrypt hash in data.sql.

📁 Endpoints (Short Overview)
- POST /parking-session/check-in
- POST /parking-session/check-out
- GET /parking-session/vehicle/{licensePlate}
- GET /parking-session/lot/{lotId}
- GET /parking-session
- POST /vehicles
- PUT /vehicles/{licensePlate}
- GET /vehicles/{plate}
- GET /vehicles
- POST /lots
- PUT /lots/{lotId}
- GET /lots/{lotId}
- GET /lots

📄 Document drawing Detailed API documentation is available at:
- http://localhost:8080/swagger-ui/index.html
- http://localhost:8080/v3/api-docs.yaml

## Postman Collection
You can find the Postman collection inside the `/postman` folder:
- SmartPark.postman_collection.json
Import these into Postman to test all API endpoints.

📝 Notes
This project focuses on:
- Clean service boundaries
- Simple domain modeling
- Basic concurrency safety
- Readable and maintainable code
  It’s intentionally lightweight and easy to understand.
