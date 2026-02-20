# Course Registration System (CRS)

**Institute of Software Engineering – CMJD | OOP Module Coursework**

A desktop application built with **JavaFX**, **Hibernate ORM**, and **MySQL** following a layered architecture.

---

## Tech Stack

| Layer              | Technology                    |
|--------------------|-------------------------------|
| Presentation       | JavaFX 21 + FXML              |
| Business Logic     | Plain Java Services           |
| Persistence        | Hibernate ORM 6.4 + DAO pattern |
| Database           | MySQL 8                       |
| Build Tool         | Maven                         |

---

## OOP Concepts Demonstrated

| Concept         | Where Applied                                                  |
|-----------------|----------------------------------------------------------------|
| Inheritance     | `User` → `Student`, `Faculty`, `Admin`                        |
| Abstraction     | Abstract `User` class, `GenericDAO<T,ID>` interface           |
| Encapsulation   | Private fields + getters/setters in all model classes          |
| Polymorphism    | `getDashboardTitle()` overridden in each User subclass; DAO implementations |

---

## System Requirements

- Java 17+
- Maven 3.6+
- MySQL 8.x running on localhost:3306

---

## Setup Instructions

### 1. Configure Database
Edit `src/main/resources/hibernate.cfg.xml`:
```xml
<property name="hibernate.connection.username">YOUR_MYSQL_USER</property>
<property name="hibernate.connection.password">YOUR_MYSQL_PASSWORD</property>
```

### 2. Run the Application
```bash
mvn javafx:run
```
The database `course_registration_db` is created automatically on first run.

### 3. Load Sample Data
After the first run, execute the SQL file:
```bash
mysql -u root -p course_registration_db < database/crs_dump.sql
```

### 4. Default Login
| Username | Password | Role  |
|----------|----------|-------|
| admin    | admin123 | ADMIN |

---

## Features

### Role-Based Access Control
| Feature              | ADMIN | FACULTY | STUDENT |
|----------------------|-------|---------|---------|
| Manage Courses       | ✅    | ✅      | View only |
| Manage Students      | ✅    | ✅      | ❌       |
| Enroll / Drop        | ✅    | ✅      | ✅ (own) |
| Assign Grades        | ✅    | ✅      | ❌       |
| View Reports         | ✅    | ✅      | ❌       |

### Core Functionalities
- Course CRUD with prerequisite management
- Student registration and profile management
- Enrollment with prerequisite checking + capacity validation
- Drop course within semester
- Grade assignment → Academic Record creation
- GPA calculation
- Reports: enrollment stats, vacancies, student schedules, GPA

---

## Project Structure

```
src/main/java/com/crs/
├── Main.java                    ← JavaFX entry point
├── enums/                       ← UserRole, EnrollmentStatus, Grade
├── model/                       ← Hibernate entities (User, Student, Faculty, Admin, Course, Enrollment, AcademicRecord)
├── dao/                         ← DAO interfaces + implementations
├── service/                     ← Business logic layer
├── util/                        ← HibernateUtil, PasswordUtil, SessionManager
└── ui/                          ← JavaFX controllers
src/main/resources/
├── hibernate.cfg.xml
└── fxml/                        ← login, main, course, student, enrollment, report
```
