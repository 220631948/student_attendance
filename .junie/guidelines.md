# Project Guidelines: School Attendance System

This document outlines the build process, testing procedures, and development standards for this project.

## 1. Build and Configuration Instructions

### Prerequisites
- Java JDK 17 or higher
- Apache Maven 3.x

### Project Setup
1.  **Clone the repository.**
2.  **Database Configuration**:
    - The project uses MySQL for the production environment and H2 for testing.
    - Production settings are in `src/main/resources/application.properties`.
    - Test settings are in `src/test/resources/application-test.properties`.

### Build Commands
-   **Clean and Build**:
    ```bash
    mvn clean install
    ```
-   **Run the Application**:
    ```bash
    mvn spring-boot:run
    ```

## 2. Testing Information

### Running Tests
-   **Run all tests**:
    ```bash
    mvn test
    ```
-   **Run a specific test**:
    ```bash
    mvn test -Dtest=TestClassName
    ```

### Adding New Tests
- Use **JUnit 5** for writing tests.
- Mock external dependencies using **Mockito** where appropriate.
- Follow the Arrange-Act-Assert (AAA) pattern.
- Ensure all business logic is covered by unit tests.

### Test Example
To demonstrate the creation and testing of a domain entity using the required design patterns (Builder and Factory), see the following example:

#### Domain Object with Builder Pattern
```java
// src/main/java/com/schoolattendance/domain/Student.java
public class Student {
    private final String id;
    private final String name;
    private final String email;

    private Student(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
    }

    public static class Builder {
        private String id;
        private String name;
        private String email;

        public Builder setId(String id) { this.id = id; return this; }
        public Builder setName(String name) { this.name = name; return this; }
        public Builder setEmail(String email) { this.email = email; return this; }
        public Student build() { return new Student(this); }
    }
}
```

#### Factory Pattern for Validated Creation
```java
// src/main/java/com/schoolattendance/factory/StudentFactory.java
public class StudentFactory {
    public static Student createStudent(String id, String name, String email) {
        if (id == null || id.isEmpty() || name == null || name.isEmpty()) {
            return null;
        }
        return new Student.Builder()
                .setId(id)
                .setName(name)
                .setEmail(email)
                .build();
    }
}
```

#### Corresponding Unit Test
```java
// src/test/java/com/schoolattendance/factory/StudentFactoryTest.java
@Test
public void createStudent_Success() {
    Student student = StudentFactory.createStudent("1", "John Doe", "john@example.com");
    assertNotNull(student);
    assertEquals("1", student.getId());
}
```

## 3. Additional Development Information

### Architecture Layers
- **Controller**: Web/REST interface. Uses DTOs for input/output. NEVER expose entities directly.
- **Service**: Business logic. Depends on Repository and other Service interfaces (DIP).
- **Repository**: Persistence layer using Spring Data JPA.
- **Domain**: Domain objects and business entities.

### Design Pattern Enforcement
- **Builder Pattern**: Used for creating complex domain objects.
- **Factory Pattern**: Centralized entity creation with validation logic.
- **Strategy Pattern**: Used for business rules, such as attendance calculation algorithms, allowing for extensibility (OCP).
- **Facade Pattern**: Used to simplify complex logic like detention management.
- **Repository Pattern**: Abstracts data access.

### SOLID Principles
1.  **Single Responsibility (SRP)**: Each class should have one, and only one, reason to change.
2.  **Open/Closed (OCP)**: Code should be open for extension but closed for modification. Use interfaces and strategies.
3.  **Liskov Substitution (LSP)**: Subtypes must be substitutable for their base types.
4.  **Interface Segregation (ISP)**: Favor many small, client-specific interfaces over one large general-purpose interface.
5.  **Dependency Inversion (DIP)**: High-level modules should not depend on low-level modules; both should depend on abstractions. Always use constructor injection.

### Code Style Guidelines
- Follow standard Java naming conventions.
- Maintain consistency with the existing codebase (indentation, import ordering).
- Use DTOs and Mappers for data transfer between layers.
- Avoid "God classes" by delegating responsibilities according to patterns.
