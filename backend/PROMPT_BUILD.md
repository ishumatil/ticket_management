# Ticket Management System - Test Case Generation Prompt

## Project Overview

This is a Spring Boot-based Ticket Management System that provides RESTful APIs for managing events and ticket reservations. The application uses Spring Data JPA for persistence, H2 database for development, Spring Security for authentication, and Swagger/OpenAPI for API documentation.

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.1.0
- **Spring Data JPA**: For data persistence
- **Spring Security**: For authentication and authorization
- **H2 Database**: In-memory database for development
- **Lombok**: To reduce boilerplate code
- **SpringDoc OpenAPI**: For API documentation (v2.2.0)
- **JUnit 5**: Testing framework
- **Mockito**: Mocking framework (v5.1.0)
- **Spring Boot Test**: For integration testing
- **Spring Security Test**: For security testing

## Application Architecture

### Entities
- **Event** (`com.ticket.management.entity.Event`)
  - Fields: `id`, `name`, `date`, `location`
  - Relationships: One-to-Many with Ticket

- **Ticket** (`com.ticket.management.entity.Ticket`)
  - Fields: `id`, `seatNumber`, `isReserved`
  - Relationships: Many-to-One with Event

### Repositories
- **EventRepository** (`com.ticket.management.repository.EventRepository`)
  - Custom query: `findByNameContainingIgnoreCase(String name)`

- **TicketRepository** (`com.ticket.management.repository.TicketRepository`)
  - Custom query: `findByEventId(Long eventId)`

### Services
- **EventService** / **EventServiceImpl** (`com.ticket.management.services`)
  - Methods: `getAllEvents()`, `getEventById()`, `createEvent()`, `updateEvent()`, `deleteEvent()`

- **TicketService** / **TicketServiceImpl** (`com.ticket.management.services`)
  - Methods: `getTicketsByEvent()`, `getTicket()`, `reserveTicket()`

### Controllers
- **EventController** (`com.ticket.management.controllers.EventController`)
  - REST endpoints for CRUD operations on events

- **TicketController** (`com.ticket.management.controllers.TicketController`)
  - REST endpoints for ticket operations including reservation

### Configuration
- **SecurityConfig** (`com.ticket.management.configurations.SecurityConfig`)
- **SwaggerConfig** (`com.ticket.management.configurations.SwaggerConfig`)

## Existing Test Coverage

The project has comprehensive test coverage across all layers:

1. **Repository Tests**: `EventRepositoryTest`, `TicketRepositoryTest`
2. **Service Tests**: `EventServiceImplTest`, `TicketServiceImplTest`
3. **Controller Tests**: `EventControllerTest`, `TicketControllerTest`
4. **Configuration Tests**: `SwaggerConfigTest`

---

## PROMPT FOR GENERATING TEST CASES

Use this prompt when creating test cases for any new features or components in the Ticket Management System:

```
I need comprehensive test cases for the Ticket Management System using the following testing patterns and conventions:

## Testing Framework & Dependencies
- JUnit 5 (Jupiter)
- Mockito 5.1.0 for mocking
- Spring Boot Test with Spring Security Test
- @DataJpaTest for repository layer testing

## Test Structure Requirements

### 1. Repository Layer Tests
For repository tests, use the following pattern:

```java
@DataJpaTest
public class [EntityName]RepositoryTest {

    @Autowired
    private [EntityName]Repository repository;

    @BeforeEach
    void setUp() {
        // Setup test data if needed
    }

    @Test
    void [methodName]_Should[ExpectedBehavior]_When[Condition]() {
        // Given - Setup test data

        // When - Execute the method

        // Then - Assert results with descriptive messages
        assertEquals(expected, actual, "Descriptive message");
    }
}
```

**Key Points for Repository Tests:**
- Use `@DataJpaTest` annotation for repository integration tests
- Use `@Autowired` to inject the repository
- Test custom query methods (e.g., `findByNameContainingIgnoreCase`, `findByEventId`)
- Test both positive and negative scenarios
- Include case-insensitive search tests where applicable
- Verify empty results when no data matches

### 2. Service Layer Tests
For service layer tests, use the following pattern:

```java
class [ServiceName]ImplTest {

    @InjectMocks
    private [ServiceName]Impl service;

    @Mock
    private [RepositoryName] repository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void [methodName]_Should[ExpectedBehavior]_When[Condition]() {
        // Given
        // Setup mocks and test data
        when(repository.someMethod(args)).thenReturn(expectedValue);

        // When
        // Execute the service method
        ResultType result = service.methodUnderTest(args);

        // Then
        // Assert the result
        assertEquals(expected, result, "Descriptive message");
        // Verify mock interactions
        verify(repository, times(1)).someMethod(args);
    }
}
```

**Key Points for Service Tests:**
- Use `@Mock` for dependencies and `@InjectMocks` for the service under test
- Initialize mocks with `MockitoAnnotations.openMocks(this)` in `@BeforeEach`
- Test all CRUD operations: Create, Read, Update, Delete
- Test both success and failure paths (e.g., entity exists vs. doesn't exist)
- Use `Optional.of()` and `Optional.empty()` appropriately
- Verify mock interactions with `verify(mock, times(n)).method(args)`
- Use `verify(mock, never()).method(args)` for operations that shouldn't happen
- Test edge cases (e.g., already reserved tickets, nonexistent entities)

### 3. Controller Layer Tests
For controller tests, use the following pattern:

```java
class [ControllerName]Test {

    @InjectMocks
    private [ControllerName] controller;

    @Mock
    private [ServiceName] service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void [methodName]_Should[ExpectedBehavior]() {
        // Given
        // Setup mocks
        when(service.someMethod(args)).thenReturn(expectedValue);

        // When
        ResponseEntity<Type> response = controller.methodUnderTest(args);

        // Then
        assertEquals(ResponseEntity.ok(expectedValue), response, "Descriptive message");
        verify(service, times(1)).someMethod(args);
    }
}
```

**Key Points for Controller Tests:**
- Mock the service layer dependencies
- Test HTTP response codes: 200 OK, 201 Created, 204 No Content, 404 Not Found
- Test `ResponseEntity` return types
- Verify service layer calls
- Test both success scenarios (200 OK, 201 Created, 204 No Content)
- Test failure scenarios (404 Not Found)
- Use `ResponseEntity.ok()`, `ResponseEntity.notFound().build()`, `ResponseEntity.noContent().build()`

## Test Naming Conventions
Follow this naming pattern for test methods:
```
[methodName]_Should[ExpectedBehavior]_When[Condition]
```

Examples:
- `getAllEvents_ShouldReturnAllEvents()`
- `getEventById_ShouldReturnEvent_whenEventExists()`
- `deleteEvent_ShouldReturnFalse_whenEventDoesNotExist()`
- `reserveTicket_ShouldReturnReservedTicket_WhenNotAlreadyReserved()`

## Given-When-Then Structure
All test methods should follow the Given-When-Then pattern with clear comments:

```java
@Test
void testMethod() {
    // Given - Describe the initial context/setup
    // Setup test data and mocks

    // When - Describe the action being tested
    // Execute the method under test

    // Then - Describe the expected outcome
    // Assert results and verify interactions
}
```

## Assertion Best Practices
- Always include descriptive messages in assertions
- Use appropriate JUnit 5 assertions:
  - `assertEquals(expected, actual, "message")`
  - `assertTrue(condition, "message")`
  - `assertFalse(condition, "message")`
  - `assertNotNull(object, "message")`
  - `assertNull(object, "message")`
- For collections, use `assertEquals()` for size and `stream().anyMatch()` for content verification

## Mock Verification Patterns
- Verify exact number of calls: `verify(mock, times(1)).method(args)`
- Verify no interactions: `verify(mock, never()).method(args)`
- Use `any(ClassName.class)` for flexible argument matching
- Use `eq(value)` when mixing matchers and concrete values

## Test Coverage Requirements
For each component, create tests covering:

1. **Happy Path**: Normal successful operations
2. **Edge Cases**: Boundary conditions, empty results
3. **Error Handling**: Entity not found, invalid input, already processed
4. **State Verification**: Check that state changes occur correctly
5. **Interaction Verification**: Verify that dependencies are called correctly

## Special Testing Scenarios

### For Event Management:
- Test CRUD operations for events
- Test case-insensitive name search
- Test retrieval of events with no matches
- Test update operations on existing and non-existing events
- Test delete operations with verification

### For Ticket Management:
- Test ticket retrieval by event ID
- Test ticket reservation logic (reserve only if not already reserved)
- Test retrieving tickets for specific events
- Test handling of already reserved tickets
- Test null returns for non-existent tickets

### For Configuration:
- Test bean creation and configuration
- Test security configurations
- Test Swagger/OpenAPI setup

## Package Structure for Tests
Tests should mirror the main source structure:
```
src/test/java/com/ticket/management/
├── configurations/
│   └── [Config]Test.java
├── controllers/
│   └── [Controller]Test.java
├── repository/
│   └── [Repository]Test.java
└── services/
    └── [ServiceImpl]Test.java
```

## Additional Guidelines
1. Keep tests focused and test one behavior per test method
2. Use meaningful test data that represents realistic scenarios
3. Avoid test interdependence - each test should be independent
4. Clean up resources in `@AfterEach` if needed
5. Use `@BeforeEach` for common setup
6. Prefer composition over inheritance in test classes
7. Mock external dependencies, not the class under test
8. Test both positive and negative scenarios for every method
9. Include boundary value tests where applicable
10. Ensure tests are deterministic and repeatable

---

Now, generate comprehensive test cases for [SPECIFY YOUR COMPONENT/FEATURE HERE] following all the patterns, conventions, and best practices outlined above.
```

## Usage Instructions

When using this prompt:

1. **Replace the placeholder**: Change `[SPECIFY YOUR COMPONENT/FEATURE HERE]` with the specific component you want to test (e.g., "EventController", "new PaymentService", "UserRepository")

2. **Provide context**: Include relevant details about:
   - Entity structure and relationships
   - Service methods and their responsibilities
   - Controller endpoints and HTTP methods
   - Any business rules or validation logic

3. **Specify coverage needs**: Mention if you need:
   - Integration tests
   - Unit tests
   - Security tests
   - Performance tests

4. **Include edge cases**: List any specific edge cases or scenarios unique to your feature that should be tested

## Example Usage

```
Using the test generation prompt above, generate comprehensive test cases for:

Component: PaymentService
Methods to test:
- processPayment(Long ticketId, PaymentDetails details)
- refundPayment(Long paymentId)
- getPaymentHistory(Long userId)

Business Rules:
- Payment can only be processed for reserved tickets
- Refunds are only allowed within 24 hours
- Payment history should be sorted by date descending

Please generate tests covering all scenarios including error cases.
```

## Running Tests

Execute tests using Maven:

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=EventServiceImplTest

# Run tests with coverage
mvn test jacoco:report
```

## Continuous Integration

Tests should be run automatically on every commit and pull request to ensure code quality and prevent regressions.

---

**Note**: This prompt template ensures consistency across all test cases in the Ticket Management System and maintains high code quality standards.
