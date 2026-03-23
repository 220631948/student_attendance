# Database Seeder Documentation: Primary School Student Attendance App

This document outlines the database seeding system for the **School Attendance System**. The seeder is designed to provide a realistic "Primary School" environment for development, testing, and UI demonstrations.

## 1. Seeder Implementation Overview

The seeding system is implemented using a **Spring Boot `CommandLineRunner`** in the `AppStartupRunner` class. This ensures that the data is loaded automatically whenever the application starts, provided the database is empty.

### Core Features:
- **Idempotency**: The seeder checks for existing data before inserting, making it safe to run multiple times.
- **SOLID Compliance**: Uses the **Strategy**, **Factory**, and **Builder** patterns already established in the project.
- **Security**: Password hashing is handled via `BCryptPasswordEncoder` (strength 12) during user creation.
- **Realistic Data**: Includes localized South African student names, grades (1-7), and weighted randomized attendance statuses.

---

## 2. Seeded Data Summary

### 👩‍🏫 Users (Authentication)
| Username | Password | Role | Description |
| :--- | :--- | :--- | :--- |
| `admin` | `admin123` | `ADMIN` | Full system access (Scholar CRUD, Reports) |
| `teacher1` | `teacher123` | `TEACHER` | Class-level access (Mark Attendance) |
| `teacher2` | `teacher123` | `TEACHER` | Class-level access |
| `teacher3` | `teacher123` | `TEACHER` | Class-level access |

### 🏫 Academic Data
**Modules (Subjects):**
- `ENG101`: English Language Arts
- `MATH101`: Mathematics
- `SCI101`: Natural Sciences
- `SS101`: Social Sciences
- `EMS101`: Economic & Management Sciences
- `LO101`: Life Orientation
- `ARTS101`: Creative Arts

**Grades:**
- Grade 1 through Grade 7 (Distributed among 28 scholars).

### 📋 Attendance Data
- **History**: Last 5 weekdays of records for every student.
- **Distribution**:
    - **Present (85%)**: Standard arrival.
    - **Late (10%)**: Logged with the reason *"Late for school due to transport"*.
    - **Absent (5%)**: Logged with the reason *"Family emergency or sickness"*.

---

## 3. How to Run the Seeder

The seeder runs automatically on application startup. You can trigger it by running:

```bash
# Using Maven
mvn spring-boot:run

# Or via Docker Compose
docker-compose up --build
```

**Note:** If your database already contains data, the seeder will skip the insertion. To force a re-seed, clear the tables first:
`TRUNCATE TABLE attendance, detention, module, scholar, refresh_tokens, users;`

---

## 4. SQL Reference (Optional Manual Insert)

For manual database initialization, use the following sample SQL logic:

```sql
-- Sample User Insert (Password hashed for BCrypt)
INSERT INTO users (username, password, role) VALUES 
('admin', '$2a$12$R.0ZpW6m2B7/fR9Yf.F0U.y4G5r6t7y8u9i0o1p2q3w4e5r6t7y8u', 'ADMIN');

-- Sample Scholar Insert
INSERT INTO scholar (cemis_number, first_name, last_name, grade, email) VALUES 
('CEMIS001', 'John', 'Smith', 'Grade 1', 'john.smith@primary.edu.za');

-- Sample Attendance Insert
INSERT INTO attendance (attendance_id, scholar_cemis_number, attendance_date, time, status) VALUES 
(UUID(), 'CEMIS001', CURDATE(), '08:00:00', 'PRESENT');
```

---

## 5. UI/UX Support

The seeded data is specifically designed to support the following dashboard features:
- **Attendance Percentage Charts**: Multi-day history allows for line/bar charts showing attendance trends.
- **Grade-based Filtering**: Scholars are distributed across Grade 1-7 to test class-based marking views.
- **Detention Logic**: Excessive "Late" or "Absent" statuses can be used to trigger automated detention workflows in the `DetentionFacade`.
