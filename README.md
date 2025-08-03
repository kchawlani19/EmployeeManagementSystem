# Employee Management System with Attendance Tracking

A Spring Boot-based backend application for managing employee records and tracking attendance with MySQL integration. The project emphasizes a clean, layered architecture with DTOs, services, repositories, and controllers, incorporating robust input validation and custom exception handling.

## 📖 Table of Contents
- [Project Overview](#project-overview)
- [Features](#features)
    - [Employee Module](#employee-module)
    - [Attendance Module](#attendance-module)
- [Technologies Used](#technologies-used)
- [Project Structure](#project-structure)
- [Flow Diagrams](#flow-diagrams)
- [API Endpoints](#api-endpoints)
- [Sample JSON Payloads](#sample-json-payloads)
- [Setup Instructions](#setup-instructions)
- [Validation and Exception Handling](#validation-and-exception-handling)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [Author](#author)
- [License](#license)

## 📋 Project Overview
The Employee Management System is a RESTful API built with Spring Boot to manage employee data and track attendance. It provides endpoints for CRUD operations on employees and attendance tracking with punch-in/punch-out functionality. The system ensures data integrity through validations, prevents errors like duplicate punch-ins, and calculates total hours worked automatically. The architecture follows best practices with separation of concerns, making it scalable and maintainable.

## ✅ Features

### 👨‍💼 Employee Module
- **CRUD Operations**:
    - **Create**: Add new employees with detailed information.
    - **Read**: Retrieve all employees or a specific employee by ID.
    - **Update**: Modify existing employee details.
    - **Delete**: Remove an employee from the system.

- **Fields**:
    - **Name**: Full name of the employee (string).
    - **Email**: Employee's email address (unique, validated format).
    - **Phone**: Contact number (validated format, e.g., 10 digits).
    - **Designation**: Job title (e.g., Software Engineer, Manager).
    - **Salary**: Monthly salary (non-negative numeric value).
    - **WorkType**: Enum (FULL_TIME, PART_TIME, CONTRACT).
    - **ReportingManagerId**: ID of the reporting manager (optional, references another employee).

- **Validations**:
    - `@NotBlank` for Name and Designation.
    - `@Email` for Email to ensure valid format.
    - `@Size` for Phone (e.g., 10 digits).
    - `@NotNull` for Salary and WorkType.
    - Custom validation for unique email and phone number formats.
    - DTO-Based Validation: Uses `EmployeeDTO` for input and `EmployeeResponseDTO` for output to ensure clean data transfer.
    - Custom Exception Handling: Throws `ResourceNotFoundException` for invalid IDs and `InvalidInputException` for validation errors.

### ⏱️ Attendance Module
- **Punch-In**:
    - Records the current timestamp as the punch-in time for an employee.
    - Prevents duplicate punch-ins for the same employee on the same date.

- **Punch-Out**:
    - Updates the attendance record with the punch-out timestamp.
    - Automatically calculates total hours worked (in HH:mm format).

- **Validations**:
    - Ensures punch-in and punch-out occur on the same date.
    - Prevents punch-out without a corresponding punch-in.
    - Response: Returns formatted total hours worked in the API response.

- **Custom Exception Handling**:
    - Throws `AttendanceAlreadyExistsException` for duplicate punch-ins.
    - Throws `InvalidAttendanceException` for invalid punch-out attempts.

## 🛠️ Technologies Used
- **Java**: 17
- **Spring Boot**: 3.x
- **Spring Data JPA**: For database operations with MySQL
- **MySQL**: Persistent database storage
- **Maven**: Dependency management
- **Lombok**: To reduce boilerplate code
- **Jakarta Validation**: For input validation (`@NotBlank`, `@Email`, etc.)
- **Spring REST**: For building RESTful APIs
- **Postman**: For testing APIs
- **Optional**: Swagger for API documentation (can be enabled)

## 📂 Project Structure
```
EmployeeManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/com/example/employeemanagement/
│   │   │   ├── controller/
│   │   │   │   ├── EmployeeController.java
│   │   │   │   └── AttendanceController.java
│   │   │   ├── service/
│   │   │   │   ├── EmployeeService.java
│   │   │   │   ├── AttendanceService.java
│   │   │   │   └── impl/
│   │   │   │       ├── EmployeeServiceImpl.java
│   │   │   │       └── AttendanceServiceImpl.java
│   │   │   ├── model/
│   │   │   │   ├── Employee.java
│   │   │   │   └── Attendance.java
│   │   │   ├── dto/
│   │   │   │   ├── EmployeeDTO.java
│   │   │   │   ├── EmployeeResponseDTO.java
│   │   │   │   ├── AttendanceDTO.java
│   │   │   │   └── AttendanceResponseDTO.java
│   │   │   ├── repository/
│   │   │   │   ├── EmployeeRepository.java
│   │   │   │   └── AttendanceRepository.java
│   │   │   ├── exception/
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── AttendanceAlreadyExistsException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── config/
│   │   │   │   └── AppConfig.java
│   │   │   └── EmployeeManagementApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/employeemanagement/
└── pom.xml
```

- **Controller**: Handles HTTP requests and responses.
- **Service**: Contains business logic and interfaces for employee and attendance operations.
- **Model**: JPA entities for Employee and Attendance.
- **DTO**: Data Transfer Objects for request and response payloads.
- **Repository**: Spring Data JPA repositories for database interactions.
- **Exception**: Custom exceptions and global exception handler.
- **Config**: Application configuration (e.g., beans, if needed).
- **application.properties**: Configuration for MySQL, JPA, and server settings.

## 📈 Flow Diagrams

### 🔁 Overall System Flow
```mermaid
flowchart TD
    UI[Client/Postman] -->|HTTP Request| Controller
    Controller -->|Validate DTO| Service
    Service -->|Business Logic| Repository
    Repository -->|JPA Queries| DB[(MySQL Database)]
    DB -->|Data| Repository
    Repository -->|Entities| Service
    Service -->|Response DTO| Controller
    Controller -->|HTTP Response| UI
    Service -->|Throw Exception| ExceptionHandler[GlobalExceptionHandler]
    ExceptionHandler -->|Error Response| Controller
```

### 🧑 Employee Flow
```mermaid
sequenceDiagram
    participant Client
    participant EmployeeController
    participant EmployeeService
    participant EmployeeRepository
    Client->>EmployeeController: POST /api/employees
    EmployeeController->>EmployeeService: saveEmployee(EmployeeDTO)
    EmployeeService->>EmployeeRepository: findByEmail(dto.email)
    EmployeeRepository-->>EmployeeService: Optional.empty
    EmployeeService->>EmployeeRepository: save(employee)
    EmployeeRepository-->>EmployeeService: Employee saved
    EmployeeService-->>EmployeeController: EmployeeResponseDTO
    EmployeeController-->>Client: 201 Created
```

### ⏱️ Attendance Punch-In Flow
```mermaid
sequenceDiagram
    participant Client
    participant AttendanceController
    participant AttendanceService
    participant AttendanceRepository
    Client->>AttendanceController: POST /api/attendance/punch-in
    AttendanceController->>AttendanceService: punchIn(AttendanceDTO)
    AttendanceService->>AttendanceRepository: findByEmployeeIdAndDate(dto.employeeId, today)
    AttendanceRepository-->>AttendanceService: Optional.empty
    AttendanceService->>AttendanceRepository: save(new Attendance)
    AttendanceRepository-->>AttendanceService: Saved Attendance
    AttendanceService-->>AttendanceController: AttendanceResponseDTO
    AttendanceController-->>Client: 200 OK
```

### ⏳ Attendance Punch-Out Flow
```mermaid
sequenceDiagram
    participant Client
    participant AttendanceController
    participant AttendanceService
    participant AttendanceRepository
    Client->>AttendanceController: POST /api/attendance/punch-out/{attendanceId}
    AttendanceController->>AttendanceService: punchOut(attendanceId)
    AttendanceService->>AttendanceRepository: findById(attendanceId)
    AttendanceRepository-->>AttendanceService: Attendance found
    AttendanceService->>AttendanceRepository: save(updated Attendance)
    AttendanceRepository-->>AttendanceService: Updated Attendance
    AttendanceService-->>AttendanceController: AttendanceResponseDTO with hours
    AttendanceController-->>Client: 200 OK
```

## 🌐 API Endpoints

### Employee APIs
| Method | Endpoint               | Description                     |
|--------|------------------------|---------------------------------|
| POST   | /api/employees         | Create a new employee           |
| GET    | /api/employees         | Get all employees               |
| GET    | /api/employees/{id}    | Get employee by ID              |
| PUT    | /api/employees/{id}    | Update employee details         |
| DELETE | /api/employees/{id}    | Delete an employee              |

### Attendance APIs
| Method | Endpoint                             | Description                          |
|--------|--------------------------------------|--------------------------------------|
| POST   | /api/attendance/punch-in            | Record punch-in for an employee      |
| POST   | /api/attendance/punch-out/{attendanceId} | Record punch-out and calculate hours |
| GET    | /api/attendance                      | Get all attendance records           |

## 📦 Sample JSON Payloads

### ➕ Add Employee
```json
{
  "name": "Khushi Chawlani",
  "email": "khushi@example.com",
  "phone": "9876543210",
  "designation": "Software Engineer",
  "salary": 60000,
  "workType": "FULL_TIME",
  "reportingManagerId": 1
}
```

### 🕒 Punch-In
```json
{
  "employeeId": 1
}
```

### 🕔 Punch-Out Response (Example)
```json
{
  "id": 1,
  "employeeId": 1,
  "punchInTime": "2025-08-03T09:00:00",
  "punchOutTime": "2025-08-03T17:00:00",
  "totalHours": "08:00"
}
```

## ⚙️ Setup Instructions

### Prerequisites
- **Java**: 17
- **Maven**: 3.8.x or higher
- **MySQL**: 8.x
- **Postman**: For testing APIs
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code

### Steps
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/kchawlani19/EmployeeManagementSystem.git
   cd EmployeeManagementSystem
   ```

2. **Set Up MySQL Database**:
    - Create a database:
      ```sql
      CREATE DATABASE employee_management;
      ```

3. **Configure application.properties**:
    - Update `src/main/resources/application.properties`:
      ```properties
      spring.datasource.url=jdbc:mysql://localhost:3306/employee_management
      spring.datasource.username=root
      spring.datasource.password=yourpassword
      spring.jpa.hibernate.ddl-auto=update
      spring.jpa.show-sql=true
      server.port=8080
      ```

4. **Build the Project**:
   ```bash
   mvn clean install
   ```

5. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

6. **Test APIs**:
    - Open Postman and use the endpoints listed above with the sample JSON payloads.
    - Base URL: `http://localhost:8080`

## 🛡️ Validation and Exception Handling

### Input Validation:
- Uses Jakarta Validation annotations (`@NotBlank`, `@Email`, `@Size`, `@NotNull`).
- Custom validators for phone number format and unique email checks.
- DTOs ensure clean data transfer between layers.

### Exception Handling:
- Centralized via `@ControllerAdvice` in `GlobalExceptionHandler`.
- Custom exceptions:
    - `ResourceNotFoundException`: For invalid employee or attendance IDs (HTTP 404).
    - `AttendanceAlreadyExistsException` : For duplicate punch-ins on the same date (HTTP 400).
  
```json
{
  "error": "DuplicatePunchInException",
  "message": "Employee already punched in today",
  "status": 400
}
```


## 🤝 Contributing
Contributions are welcome! To contribute:
1. Fork the repository.
2. Create a feature branch (`git checkout -b feature/your-feature`).
3. Commit changes (`git commit -m "Add your feature"`).
4. Push to the branch (`git push origin feature/your-feature`).
5. Open a Pull Request.

## 🙌 Author
**Khushi Chawlani**  
Spring Boot | Java | ATSE @ Red Hat  
Feel free to connect or provide feedback via GitHub!
