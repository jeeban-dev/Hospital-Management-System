# Hospital Management System — Patient Appointment System

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.11-brightgreen?style=flat-square&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![Maven](https://img.shields.io/badge/Maven-3.x-red?style=flat-square&logo=apachemaven)
![Frontend](https://img.shields.io/badge/Frontend-HTML_CSS_JS-yellow?style=flat-square&logo=html5)

A full-stack Hospital Management System built with Java Spring Boot and Vanilla JavaScript. It enables patients to register, log in, and book appointments with doctors through a clean REST API backend.

---

## Table of Contents

- [Project Description](#project-description)
- [Key Features](#key-features)
- [Technology Stack](#technology-stack)
- [Project Architecture](#project-architecture)
- [Project Folder Structure](#project-folder-structure)
- [Installation and Setup](#installation-and-setup)
- [Database Setup](#database-setup)
- [How to Run the Project](#how-to-run-the-project)
- [API Overview](#api-overview)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

## Project Description

The Hospital Management System (HMS) digitizes the patient appointment process in a hospital. It provides a structured system for managing patients, doctors, and appointments using a layered Spring Boot backend exposed through RESTful APIs.

This project is built as a fresher-level portfolio project to demonstrate real-world Spring Boot skills including layered architecture, Spring Data JPA, DTO-based design, bean validation, and global exception handling.

---

## Key Features

- Patient registration with field-level validation
- Patient login with credential verification
- Add and manage doctors (view, deactivate)
- Book appointments with active doctors
- Auto-generated token number per doctor per day
- View all appointments with patient and doctor details
- Cancel, confirm, and complete appointments
- Admin dashboard with live hospital statistics
- Consistent API response wrapper for all endpoints
- Global exception handling with meaningful error messages

---

## Technology Stack

### Backend

| Technology | Details |
|---|---|
| Java | 21 |
| Spring Boot | 3.5.11 |
| Spring MVC | REST API layer |
| Spring Data JPA | Database abstraction (ORM) |
| Hibernate | JPA implementation |
| Spring Validation | Bean validation annotations |
| MySQL Connector/J | JDBC driver |
| Maven | Build and dependency management |

### Database

| Technology | Details |
|---|---|
| MySQL | 8.0 |
| Database Name | `hospital_db` |

### Frontend

| Technology | Purpose |
|---|---|
| HTML5 | Page structure |
| CSS3 | Styling (no frameworks) |
| Vanilla JavaScript | `fetch()` API calls and DOM manipulation |

---

## Project Architecture

This project follows a Layered Architecture pattern:

```
HTTP Request
     |
     v
Controller Layer       (@RestController)
     |                 Handles HTTP requests and responses
     v                 Validates input with @Valid
Service Layer          (@Service)
     |                 Contains all business logic
     v                 Enforces rules (duplicate check, date validation, token generation)
Repository Layer       (@Repository - Spring Data JPA)
     |                 Extends JpaRepository<T, Long>
     v                 Custom JPQL queries where needed
Entity Layer           (@Entity - JPA)
                       Maps Java classes to MySQL tables

DTO Layer              (Cross-cutting)
  Request DTOs         - What the client sends in (with @Valid constraints)
  Response DTOs        - What the server returns (passwords excluded)
  ApiResponse<T>       - Universal response envelope for all endpoints

Exception Layer
  GlobalExceptionHandler   (@ControllerAdvice)
  ResourceNotFoundException     (404)
  DuplicateResourceException    (409)
  InvalidCredentialsException   (401)
  BadRequestException           (400)
```

### Standard API Response Format

Every endpoint returns a consistent JSON envelope:

```json
{
  "success": true,
  "message": "Patient registered successfully!",
  "data": { ... },
  "timestamp": "2024-03-15T10:30:00"
}
```

---

## Project Folder Structure

```
hospital-management-system/
|
|-- pom.xml
|
|-- src/
|   └── main/
|       |-- java/com/hospital/hms/
|       |   |
|       |   |-- HospitalManagementApplication.java
|       |   |
|       |   |-- controller/
|       |   |   |-- PatientController.java
|       |   |   |-- DoctorController.java
|       |   |   |-- AppointmentController.java
|       |   |   └── DashboardController.java
|       |   |
|       |   |-- service/
|       |   |   |-- PatientService.java
|       |   |   |-- DoctorService.java
|       |   |   └── AppointmentService.java
|       |   |
|       |   |-- service/impl/
|       |   |   |-- PatientServiceImpl.java
|       |   |   |-- DoctorServiceImpl.java
|       |   |   |-- AppointmentServiceImpl.java
|       |   |   └── DashboardService.java
|       |   |
|       |   |-- repository/
|       |   |   |-- PatientRepository.java
|       |   |   |-- DoctorRepository.java
|       |   |   └── AppointmentRepository.java
|       |   |
|       |   |-- entity/
|       |   |   |-- Patient.java
|       |   |   |-- Doctor.java
|       |   |   └── Appointment.java
|       |   |
|       |   |-- dto/
|       |   |   |-- request/
|       |   |   |   |-- PatientRegisterRequest.java
|       |   |   |   |-- LoginRequest.java
|       |   |   |   |-- DoctorRequest.java
|       |   |   |   └── AppointmentRequest.java
|       |   |   |
|       |   |   └── response/
|       |   |       |-- ApiResponse.java
|       |   |       |-- PatientResponse.java
|       |   |       |-- DoctorResponse.java
|       |   |       |-- AppointmentResponse.java
|       |   |       └── DashboardStatsResponse.java
|       |   |
|       |   └── exception/
|       |       |-- GlobalExceptionHandler.java
|       |       |-- ResourceNotFoundException.java
|       |       |-- DuplicateResourceException.java
|       |       |-- InvalidCredentialsException.java
|       |       └── BadRequestException.java
|       |
|       └── resources/
|           |-- application.properties
|           └── static/
|               |-- index.html
|               |-- register.html
|               |-- login.html
|               |-- doctors.html
|               |-- add-doctor.html
|               |-- book-appointment.html
|               |-- appointments.html
|               |-- dashboard.html
|               |-- style.css
|               |-- api.js
|               └── app.js
```

---

## Installation and Setup

### Prerequisites

| Tool | Version |
|---|---|
| Java JDK | 21 or above |
| Apache Maven | 3.6 or above |
| MySQL Server | 8.0 or above |
| Git | Any recent version |

### Clone the Repository

```bash
git clone https://github.com/jeeban-dev/hospital-management-system.git
cd hospital-management-system
```

---

## Database Setup

Step 1 - Create the database

Log in to MySQL and run:

```sql
CREATE DATABASE IF NOT EXISTS hospital_db;
```

Step 2 - Update credentials in `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=your_password_here
```

Step 3 - Tables are created automatically

With `spring.jpa.hibernate.ddl-auto=update`, Hibernate creates all tables on first startup.

---

## How to Run the Project

### Start the Backend

```bash
./mvnw spring-boot:run
```

The backend runs at: `http://localhost:8080`

Verify it is running by visiting:

```
http://localhost:8080/api/dashboard/stats
```

You should see:

```json
{
  "success": true,
  "message": "Dashboard stats fetched successfully",
  "data": { "totalPatients": 0, "totalDoctors": 0, "totalAppointments": 0 }
}
```

### Open the Frontend

Pages are served from Spring Boot static resources at `http://localhost:8080/index.html` and related routes.

If you change the backend port, update `BASE_URL` at the top of `src/main/resources/static/api.js`.

---

## API Overview

Base URL: `http://localhost:8080/api`

### Patient API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/patients/register` | Register a new patient |
| POST | `/patients/login` | Patient login |
| GET | `/patients` | Get all patients |
| GET | `/patients/{id}` | Get patient by ID |

Register - Request Body

```json
{
  "fullName": "Ravi Kumar",
  "email": "ravi@email.com",
  "password": "ravi123",
  "phone": "9876543210",
  "dateOfBirth": "1995-06-15",
  "gender": "Male",
  "bloodGroup": "O+",
  "address": "Bhubaneswar, Odisha"
}
```

---

### Doctor API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/doctors` | Add a new doctor |
| GET | `/doctors` | Get all doctors |
| GET | `/doctors/active` | Get only active doctors |
| GET | `/doctors/{id}` | Get doctor by ID |
| GET | `/doctors/specialization/{spec}` | Search by specialization |
| PUT | `/doctors/{id}` | Update doctor details |
| DELETE | `/doctors/{id}` | Deactivate a doctor |

Add Doctor - Request Body

```json
{
  "fullName": "Priya Sharma",
  "specialization": "Cardiology",
  "email": "priya@hospital.com",
  "phone": "9123456789",
  "qualification": "MBBS, MD Cardiology",
  "experienceYears": 12,
  "availableDays": "Mon,Tue,Wed,Thu,Fri",
  "consultationFee": 500.00
}
```

---

### Appointment API

| Method | Endpoint | Description |
|---|---|---|
| POST | `/appointments` | Book a new appointment |
| GET | `/appointments` | Get all appointments |
| GET | `/appointments/{id}` | Get appointment by ID |
| GET | `/appointments/patient/{patientId}` | Get appointments for a patient |
| GET | `/appointments/doctor/{doctorId}` | Get appointments for a doctor |
| PUT | `/appointments/{id}/confirm` | Confirm a pending appointment |
| PUT | `/appointments/{id}/cancel` | Cancel an appointment |
| PUT | `/appointments/{id}/complete` | Mark appointment as completed |

Book Appointment - Request Body

```json
{
  "patientId": 1,
  "doctorId": 2,
  "appointmentDate": "2024-04-15",
  "appointmentTime": "10:00",
  "reasonForVisit": "Chest pain and shortness of breath",
  "notes": "Currently on blood pressure medication"
}
```

Business Rules enforced in the service layer:

- Doctor must be active
- Appointment date cannot be in the past
- No double-booking for the same doctor, date, and time
- Token number auto-increments per doctor per day
- Status flow: `PENDING -> CONFIRMED -> COMPLETED` or `PENDING / CONFIRMED -> CANCELLED`

---

### Dashboard API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/dashboard/stats` | Get all hospital statistics |

Response

```json
{
  "totalPatients": 25,
  "totalDoctors": 8,
  "activeDoctors": 7,
  "totalAppointments": 120,
  "pendingAppointments": 14,
  "confirmedAppointments": 32,
  "completedAppointments": 68,
  "cancelledAppointments": 6,
  "todayAppointments": 9
}
```

---

## Future Improvements

- JWT-based authentication and authorization
- BCrypt password hashing
- Role-based access control (Admin, Doctor, Patient)
- Doctor login portal with personal schedule view
- Email notifications for booking and cancellation
- Appointment rescheduling
- Server-side pagination for large datasets
- Swagger / OpenAPI interactive documentation
- JUnit 5 unit tests and MockMvc integration tests
- Docker support with `Dockerfile` and `docker-compose.yml`

---

## Author

Jeeban Pradeep Panda

- GitHub: https://github.com/jeeban-dev
- LinkedIn: https://linkedin.com/in/jeeban-p-926b21316

---

If this project was helpful, consider giving it a star on GitHub.
