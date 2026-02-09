# Ticket Management System

A RESTful API-based ticket management system built with Spring Boot for managing events and ticket reservations.

## 🌐 Live Deployment

**The API is deployed and accessible at:**

| Service | URL |
|---------|-----|
| **API Base URL** | https://ticket-management-system-k1cg.onrender.com/api |
| **Swagger UI** | https://ticket-management-system-k1cg.onrender.com/swagger-ui/index.html |
| **OpenAPI Docs** | https://ticket-management-system-k1cg.onrender.com/v3/api-docs |
| **Health Check** | https://ticket-management-system-k1cg.onrender.com/api/events |

**Platform**: Render (Free Tier)
**Status**: 🟢 Live
**Docker**: Containerized deployment

> **Note**: Free tier apps sleep after 15 minutes of inactivity. First request after sleep may take 30-60 seconds.

---

## Table of Contents
- [Overview](#overview)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [API Endpoints](#api-endpoints)
- [Example Requests](#example-requests)
- [Testing the API](#testing-the-api)
- [Configuration](#configuration)
- [Database Access](#database-access)
- [Project Structure](#project-structure)
- [Running Tests](#running-tests)

## Overview

This Ticket Management System provides a complete solution for managing events and ticket reservations. The system supports:
- Creating and managing events (concerts, theater shows, sports events, etc.)
- Managing tickets for each event
- Reserving tickets for customers
- Tracking seat assignments and reservation status

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.1.0
- **Spring Data JPA**: For data persistence
- **Spring Security**: Security configuration
- **H2 Database**: In-memory database for development
- **Lombok**: Reduce boilerplate code
- **SpringDoc OpenAPI**: API documentation (Swagger)
- **Maven**: Build and dependency management
- **JUnit 5 & Mockito**: Testing frameworks

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK) 17** or higher
- **Maven 3.6+** (or use the Maven wrapper included)
- **Git** (optional, for cloning the repository)
- **Postman** or **cURL** (for testing API endpoints)

## Setup Instructions

### 1. Clone or Download the Project

```bash
git clone <repository-url>
cd ticket_management
```

### 2. Build the Project

Using Maven:
```bash
mvn clean install
```

Or using Maven Wrapper (if available):
```bash
./mvnw clean install
```

This will:
- Download all dependencies
- Compile the source code
- Run all unit and integration tests
- Package the application as a JAR file

### 3. Configuration

The application uses default configurations defined in `src/main/resources/application.properties`. No additional configuration is required for local development.

#### Default Configuration:
```properties
# Server Configuration
server.port=8080

# H2 Database Configuration
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=password

# H2 Console
spring.h2.console.enabled=true
spring.h2.console.path=/h2

# Swagger/OpenAPI
springdoc.api-docs.path=/v3/api-docs
```

**Note**: Currently, the application does not require API keys or authentication tokens. All endpoints are publicly accessible.

## Running the Application

### Method 1: Using Maven

```bash
mvn spring-boot:run
```

### Method 2: Using the JAR file

```bash
java -jar target/ticket_management-1.0-SNAPSHOT.jar
```

### Method 3: Using Maven Wrapper

```bash
./mvnw spring-boot:run
```

The application will start on **http://localhost:8080**

You should see output similar to:
```
Started EventApplication in X.XXX seconds
```

## API Documentation

### Swagger UI
Once the application is running, access the interactive API documentation:

**URL**: http://localhost:8080/swagger-ui/index.html

The Swagger UI provides:
- Complete API documentation
- Interactive testing interface
- Request/response examples
- Schema definitions

### OpenAPI JSON
Raw OpenAPI specification: http://localhost:8080/v3/api-docs

## API Endpoints

### Event Management Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/events` | Get all events |
| GET | `/api/events/{id}` | Get event by ID |
| POST | `/api/events` | Create a new event |
| PUT | `/api/events/{id}` | Update an existing event |
| DELETE | `/api/events/{id}` | Delete an event |

### Ticket Management Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tickets/event/{eventId}` | Get all tickets for a specific event |
| GET | `/api/tickets/{id}` | Get ticket by ID |
| POST | `/api/tickets/reserve/{ticketId}` | Reserve a ticket |

## Example Requests

### Using cURL

#### 1. Create a New Event

```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Rock Concert 2026",
    "date": "2026-06-15",
    "location": "Madison Square Garden"
  }'
```

**Expected Response** (201 Created):
```json
{
  "id": 1,
  "name": "Rock Concert 2026",
  "date": "2026-06-15",
  "location": "Madison Square Garden",
  "tickets": null
}
```

#### 2. Get All Events

```bash
curl -X GET http://localhost:8080/api/events
```

**Expected Response** (200 OK):
```json
[
  {
    "id": 1,
    "name": "Rock Concert 2026",
    "date": "2026-06-15",
    "location": "Madison Square Garden",
    "tickets": []
  }
]
```

#### 3. Get Event by ID

```bash
curl -X GET http://localhost:8080/api/events/1
```

**Expected Response** (200 OK):
```json
{
  "id": 1,
  "name": "Rock Concert 2026",
  "date": "2026-06-15",
  "location": "Madison Square Garden",
  "tickets": []
}
```

#### 4. Update an Event

```bash
curl -X PUT http://localhost:8080/api/events/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Rock Concert 2026 - Special Edition",
    "date": "2026-06-16",
    "location": "Madison Square Garden"
  }'
```

**Expected Response** (200 OK):
```json
{
  "id": 1,
  "name": "Rock Concert 2026 - Special Edition",
  "date": "2026-06-16",
  "location": "Madison Square Garden",
  "tickets": []
}
```

#### 5. Delete an Event

```bash
curl -X DELETE http://localhost:8080/api/events/1
```

**Expected Response** (204 No Content)

#### 6. Get Tickets for an Event

```bash
curl -X GET http://localhost:8080/api/tickets/event/1
```

**Expected Response** (200 OK):
```json
[
  {
    "id": 1,
    "seatNumber": "A1",
    "reserved": false,
    "event": {
      "id": 1,
      "name": "Rock Concert 2026",
      "date": "2026-06-15",
      "location": "Madison Square Garden"
    }
  }
]
```

#### 7. Reserve a Ticket

```bash
curl -X POST http://localhost:8080/api/tickets/reserve/1
```

**Expected Response** (200 OK):
```json
{
  "id": 1,
  "seatNumber": "A1",
  "reserved": true,
  "event": {
    "id": 1,
    "name": "Rock Concert 2026",
    "date": "2026-06-15",
    "location": "Madison Square Garden"
  }
}
```

#### 8. Get Ticket by ID

```bash
curl -X GET http://localhost:8080/api/tickets/1
```

**Expected Response** (200 OK):
```json
{
  "id": 1,
  "seatNumber": "A1",
  "reserved": true,
  "event": {
    "id": 1,
    "name": "Rock Concert 2026",
    "date": "2026-06-15",
    "location": "Madison Square Garden"
  }
}
```

### Using Postman

#### Setup Postman Collection

1. **Open Postman**
2. **Create a new Collection** named "Ticket Management API"
3. **Set Base URL** as a collection variable:
   - Variable: `baseUrl`
   - Value: `http://localhost:8080`

#### Example Postman Requests

##### 1. Create Event
- **Method**: POST
- **URL**: `{{baseUrl}}/api/events`
- **Headers**:
  - `Content-Type: application/json`
- **Body** (raw JSON):
```json
{
  "name": "Jazz Festival 2026",
  "date": "2026-08-20",
  "location": "Central Park"
}
```

##### 2. Get All Events
- **Method**: GET
- **URL**: `{{baseUrl}}/api/events`

##### 3. Get Event by ID
- **Method**: GET
- **URL**: `{{baseUrl}}/api/events/1`

##### 4. Update Event
- **Method**: PUT
- **URL**: `{{baseUrl}}/api/events/1`
- **Headers**:
  - `Content-Type: application/json`
- **Body** (raw JSON):
```json
{
  "name": "Jazz Festival 2026 - Extended",
  "date": "2026-08-21",
  "location": "Central Park"
}
```

##### 5. Delete Event
- **Method**: DELETE
- **URL**: `{{baseUrl}}/api/events/1`

##### 6. Get Tickets for Event
- **Method**: GET
- **URL**: `{{baseUrl}}/api/tickets/event/1`

##### 7. Reserve Ticket
- **Method**: POST
- **URL**: `{{baseUrl}}/api/tickets/reserve/1`

##### 8. Get Ticket by ID
- **Method**: GET
- **URL**: `{{baseUrl}}/api/tickets/1`

## Testing the API

### Manual Testing Steps

1. **Start the application** (see [Running the Application](#running-the-application))

2. **Create an Event**:
   ```bash
   curl -X POST http://localhost:8080/api/events \
     -H "Content-Type: application/json" \
     -d '{"name": "Test Event", "date": "2026-12-31", "location": "Test Location"}'
   ```

3. **Verify Event Creation**:
   ```bash
   curl -X GET http://localhost:8080/api/events
   ```

4. **Test Other Endpoints** using the examples above

### Testing with Swagger UI

1. Navigate to http://localhost:8080/swagger-ui/index.html
2. Expand an endpoint (e.g., POST `/api/events`)
3. Click **"Try it out"**
4. Enter request parameters/body
5. Click **"Execute"**
6. View the response

## Configuration

### Application Properties

The main configuration file is located at:
```
src/main/resources/application.properties
```

#### Key Configuration Options:

| Property | Default Value | Description |
|----------|---------------|-------------|
| `server.port` | `8080` | Server port |
| `spring.datasource.url` | `jdbc:h2:mem:testdb` | Database URL |
| `spring.datasource.username` | `sa` | Database username |
| `spring.datasource.password` | `password` | Database password |
| `spring.h2.console.enabled` | `true` | Enable H2 console |
| `spring.h2.console.path` | `/h2` | H2 console path |
| `spring.jpa.hibernate.ddl-auto` | `create-drop` | Schema generation strategy |
| `spring.jpa.show-sql` | `true` | Show SQL queries in logs |

### Customizing Configuration

To customize the configuration:

1. **Option 1**: Edit `application.properties` directly
2. **Option 2**: Create `application-local.properties` for local overrides
3. **Option 3**: Use environment variables or command-line arguments:

```bash
java -jar target/ticket_management-1.0-SNAPSHOT.jar --server.port=9090
```

### Security Configuration

Currently, the application is configured with **permissive security** (all requests allowed). This is suitable for development but should be enhanced for production:

- Location: `src/main/java/com/ticket/management/configurations/SecurityConfig.java`
- Current: All requests permitted, CSRF disabled
- Production: Implement authentication/authorization as needed

**Note**: There is no API key configuration required for this application at present.

## Database Access

### H2 Console

The application uses H2 in-memory database with a web console for database inspection.

**Access H2 Console**:
1. Ensure the application is running
2. Navigate to: http://localhost:8080/h2
3. Use the following credentials:
   - **JDBC URL**: `jdbc:h2:mem:testdb`
   - **Username**: `sa`
   - **Password**: `password`
4. Click **Connect**

**Note**: Data is stored in-memory and will be lost when the application stops.

### Database Schema

The application automatically creates the following tables:

- **events**: Stores event information
  - `id` (Long, Primary Key)
  - `name` (String)
  - `date` (String)
  - `location` (String)

- **tickets**: Stores ticket information
  - `id` (Long, Primary Key)
  - `event_id` (Long, Foreign Key)
  - `seat_number` (String)
  - `is_reserved` (Boolean)

## Project Structure

```
ticket_management/
├── src/
│   ├── main/
│   │   ├── java/com/ticket/management/
│   │   │   ├── configurations/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── SwaggerConfig.java
│   │   │   ├── controllers/
│   │   │   │   ├── EventController.java
│   │   │   │   └── TicketController.java
│   │   │   ├── entity/
│   │   │   │   ├── Event.java
│   │   │   │   └── Ticket.java
│   │   │   ├── repository/
│   │   │   │   ├── EventRepository.java
│   │   │   │   └── TicketRepository.java
│   │   │   ├── services/
│   │   │   │   ├── EventService.java
│   │   │   │   ├── EventServiceImpl.java
│   │   │   │   ├── TicketService.java
│   │   │   │   └── TicketServiceImpl.java
│   │   │   └── EventApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/ticket/management/
│           ├── configurations/
│           ├── controllers/
│           ├── repository/
│           └── services/
├── pom.xml
├── README.md
└── PROMPT_BUILD.md
```

## Running Tests

The project includes comprehensive test coverage across all layers.

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=EventServiceImplTest
```

### Run Tests with Coverage Report

```bash
mvn test jacoco:report
```

### Test Categories

- **Repository Tests**: Test data access layer with `@DataJpaTest`
- **Service Tests**: Test business logic with Mockito
- **Controller Tests**: Test REST endpoints
- **Configuration Tests**: Test Spring configuration

For detailed information about test patterns, see [PROMPT_BUILD.md](PROMPT_BUILD.md)

## Common Issues and Troubleshooting

### Port Already in Use

If port 8080 is already in use:

```bash
# Option 1: Change port in application.properties
server.port=8081

# Option 2: Use command-line argument
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

### Maven Build Fails

Ensure you have:
- JDK 17 or higher installed
- `JAVA_HOME` environment variable set correctly
- Internet connection for downloading dependencies

### Database Connection Issues

The H2 database is in-memory and should work out of the box. If you encounter issues:
1. Check the console logs for errors
2. Verify H2 console credentials
3. Ensure no conflicting database configurations

## API Response Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Request successful |
| 201 Created | Resource created successfully |
| 204 No Content | Successful deletion |
| 404 Not Found | Resource not found |
| 500 Internal Server Error | Server error |