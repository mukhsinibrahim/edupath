# EduPath — Web-Based Interactive Student Academic Advising and Career Path Planner

## Project Overview

EduPath is a modern university advising and career-readiness platform built with Spring Boot and Thymeleaf, featuring a clean Workday Student-inspired interface. It connects interactive multi-semester degree planning, automated prerequisite validation, and career path mapping with structured academic advising workflows. The system serves **Students**, **Academic Advisors**, and **Admins** through dedicated role-based portals.

---

## Tech Stack

- **Language:** Java 27
- **Framework:** Spring Boot 4.2.0
- **Security:** Spring Security (BCrypt password hashing & role-based access control)
- **Persistence:** Spring Data JPA / Hibernate
- **Templating & UI:** Thymeleaf + Centralized CSS (`Inter` typography)
- **Database:** MySQL
- **Build Tool:** Maven (Maven Wrapper `mvnw`)

---

## Prerequisites

Ensure the following tools are installed and running before starting the application locally:

- **JDK 27**
- **MySQL Server** (running on `localhost:3306`)
- **Git**

---

## Local Setup & Running the App (Windows PowerShell)

1. **Clone the repository:**
   ```powershell
   git clone https://github.com/mukhsinibrahim/edupath.git
   cd edupath
   ```

2. **Create the MySQL database:**
   Run the following SQL command in your MySQL client:
   ```sql
   CREATE DATABASE IF NOT EXISTS academic_advising_db;
   ```

3. **Configure your MySQL password:**
   Update `YOUR_MYSQL_PASSWORD` in `academic-advising-planner/src/main/resources/application.properties` (or set the `DB_PASSWORD` environment variable in PowerShell before running the app).

4. **Navigate into the inner project folder and run the application:**
   ```powershell
   cd academic-advising-planner
   .\mvnw.cmd spring-boot:run "-Dspring-boot.run.jvmArguments=-Xmx512m"
   ```

5. **Open the application in your browser:**
   Navigate to [http://localhost:8080](http://localhost:8080).

---

## Demo Credentials

On startup, `DataSeeder` automatically creates three demo accounts if they do not already exist:

| Role | Email | Password | Dashboard Route | Details |
| :--- | :--- | :--- | :--- | :--- |
| **Admin** | `admin@portal.edu` | `admin123` | `/admin/dashboard` | System Administration |
| **Advisor** | `advisor@portal.edu` | `advisor123` | `/advisor/dashboard` | Department: Computer Science |
| **Student** | `student@portal.edu` | `student123` | `/student/dashboard` | Reg No: `CS-2026-001` • BSc Computer Science (Year 2) |

---

## Development Roadmap (Milestones)

- [x] Milestone 1: Role-Based Authentication, MySQL Setup & Workday-Style Base UI
- [ ] Milestone 2: Admin Management (Courses, Prerequisites, Career Paths, Advisors)
- [ ] Milestone 3: Student Interactive Degree Planner & GPA Tracker
- [ ] Milestone 4: Career Path Explorer & Advising Appointments
- [ ] Milestone 5: Final Polish & Cloud Deployment
