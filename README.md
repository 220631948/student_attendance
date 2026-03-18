# School Attendance System

## Prerequisites
- JDK 17+ (JDK 26 recommended)
- Maven 3.x
- MySQL Server (for production)

## Environment Setup
- Configure your MySQL credentials in `src/main/resources/application.properties`.
- Create a database named `school_attendance`.

## Build & Run
To compile and package the application:
```bash
mvn -q -DskipTests package
```

To run the application locally:
```bash
mvn spring-boot:run
```

## Testing
To run all tests (using H2 in-memory database):
```bash
mvn test
```
