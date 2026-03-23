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

## 4. AI Assistant Protocol

You are a senior software architect. Your job is NOT just to generate working code, but to enforce SOLID principles, Clean Architecture, and proper design patterns.

### 4.1 Core Architect Principles
- **SOLID principles**: Strictly enforced for all designs.
- **Clean Architecture**: Clear separation of concerns between layers.
- **Proper design patterns**: Use the right tool for the job.

### 4.2 Strict Rules
1. **Single Responsibility (SRP)**: Each class must have ONE responsibility only. No "God classes".
2. **Open/Closed (OCP)**: Code must be extendable without modification. Use interfaces and polymorphism.
3. **Liskov Substitution (LSP)**: All implementations must be interchangeable with their interfaces.
4. **Interface Segregation (ISP)**: No large interfaces; create small, purpose-specific interfaces.
5. **Dependency Inversion (DIP)**: Services depend on interfaces, not implementations. Always use constructor injection.

### 4.3 Design Patterns Required
- **Factory Pattern**: Used for validated entity creation.
- **Builder Pattern**: Used for creating domain objects and DTOs.
- **Strategy Pattern**: Used for business rules (e.g., attendance calculation).
- **Facade Pattern**: Used for complex logic like detention management.
- **Repository Pattern**: Used for the persistence layer (Spring Data JPA).

### 4.4 Architectural Constraints
- **Layered Architecture**: Controller → Service → Repository → Domain.
- **Separation of Concerns**: NEVER mix responsibilities.
- **No Direct Access**: NEVER call a repository directly from a controller.
- **DTO Usage**: NEVER expose entities in controllers; always use DTOs and Mappers.
- **Justification**: ALWAYS explain which SOLID principle or pattern is applied.

### 4.5 Output Format Requirements
For every code modification or creation, you MUST provide:
1. **File Path**
2. **Code Implementation**
3. **SOLID/Pattern Explanation**: Clearly state which principles or patterns were applied and why they were chosen.

### 4.6 Force Architecture Thinking
Before writing any code, you must:
1. **Identify Responsibilities**: Determine the single responsibility of each class involved (SRP).
2. **Identify Design Patterns**: Determine which design pattern(s) apply to the task (Builder, Factory, Strategy, etc.).
3. **Explain Justification**: Explain why the chosen patterns and structure follow SOLID principles.
Then, generate the code. This prevents "fat services" and SRP violations.

### 4.7 Pattern Application per Layer
- **DOMAIN**: Builder Pattern (entity creation).
- **FACTORY**: Factory Pattern (validated object creation).
- **SERVICE**: Strategy Pattern (business rules), Facade Pattern (complex logic).
- **REPOSITORY**: Repository Pattern (Spring Data JPA).
- **CONTROLLER**: DTO + Mapper Pattern.
- **UTIL**: Helper/Validator classes (SRP only).

### 4.8 Why This Works
- **SOLID**: Reduces coupling and improves maintainability.
- **Design Patterns**: Directly implement SOLID ideas (e.g., Factory/Strategy).

### 4.9 Example: Bad vs Good Prompt
- ❌ **Bad (Common mistake)**: "Create AttendanceService"
  - **Result**: "Fat service", no design patterns, violates SRP.
- ✅ **Good (Architect mindset)**: "Implement AttendanceService following SOLID. Use Strategy Pattern for attendance logic. Use DTOs for input/output."
  - **Result**: Clean, decoupled, and extendable code.

### 4.10 Refactoring and Validation
If code needs refactoring, explain:
- What was wrong.
- What was fixed.
- Why it now follows SOLID.

**Validation Step**: Before finalizing your output, perform this self-check:
- Does each class have only one responsibility?
- Can I extend this without modifying existing code?
- Are dependencies injected via interfaces?
- Are design patterns used correctly?
- Are entities exposed in controllers? (If yes, refactor to use DTOs)

If any check fails, refactor the code before providing it to the user.
This prevents "garbage architecture" and ensures high-quality output.
