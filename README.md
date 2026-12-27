# Employee Management System

A microservices-based Employee Management System developed using Java and Spring Boot. The application manages employee and department information through independent REST APIs and demonstrates synchronous and asynchronous communication between microservices.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA and Hibernate
- PostgreSQL
- Redis
- Apache Kafka
- Spring Cloud Gateway
- OpenFeign
- RestTemplate
- Resilience4j
- React and Axios
- Maven
- Docker

## Microservices Architecture

## Architecture Diagram

```mermaid
flowchart TB
    Client["React Frontend / Postman"]

    Gateway["API Gateway :8080"]

    Employee["Employee Service :8081"]
    Department["Department Service :8082"]
    Notification["Notification Service :8083"]

    EmployeeDB[("PostgreSQL - employee_db")]
    DepartmentDB[("PostgreSQL - department_db")]
    NotificationDB[("PostgreSQL - notification_db")]

    Redis[("Redis Cache")]
    Kafka[("Apache Kafka")]

    Client --> Gateway

    Gateway --> Employee
    Gateway --> Department

    Employee <-->|"OpenFeign / RestTemplate"| Department

    Employee --> EmployeeDB
    Department --> DepartmentDB
    Notification --> NotificationDB

    Employee <--> Redis

    Employee -->|"Publishes employee events"| Kafka
    Kafka -->|"Consumes employee events"| Notification
```

The project consists of four independent Spring Boot services:

### 1. Employee Service

- Performs employee CRUD operations.
- Uses PostgreSQL for employee data storage.
- Uses Redis for caching.
- Communicates with Department Service.
- Publishes employee events to Kafka.

### 2. Department Service

- Performs department CRUD operations.
- Uses PostgreSQL for department data storage.

### 3. Notification Service

- Consumes employee events from Kafka.
- Processes employee creation, update, and deletion events.

### 4. API Gateway

- Acts as the single entry point for client requests.
- Routes requests to the appropriate microservice.

## API Documentation

All API requests are accessed through the API Gateway running on port `8080`.

### Employee Service APIs

Base URL: `http://localhost:8080/employees`

| HTTP Method | Endpoint                          | Description                               |
| ----------- | --------------------------------- | ----------------------------------------- |
| POST        | `/employees`                      | Add a new employee                        |
| GET         | `/employees`                      | Retrieve all employees                    |
| GET         | `/employees/{id}`                 | Retrieve employee by ID                   |
| PUT         | `/employees/{id}`                 | Update employee details                   |
| DELETE      | `/employees/{id}`                 | Delete an employee                        |
| GET         | `/employees/with-department/{id}` | Retrieve employee with department details |

### Department Service APIs

Base URL: `http://localhost:8080/departments`

| HTTP Method | Endpoint            | Description               |
| ----------- | ------------------- | ------------------------- |
| POST        | `/departments`      | Add a new department      |
| GET         | `/departments`      | Retrieve all departments  |
| GET         | `/departments/{id}` | Retrieve department by ID |
| PUT         | `/departments/{id}` | Update department details |
| DELETE      | `/departments/{id}` | Delete a department       |

## Key Features

- Employee and department management.
- RESTful API development.
- Database integration using Spring Data JPA.
- Redis caching.
- Inter-service communication using OpenFeign and RestTemplate.
- Circuit breaker and fallback mechanisms using Resilience4j.
- Event-driven communication using Apache Kafka.
- Centralized request routing using Spring Cloud Gateway.
- Basic React frontend integration using Axios.

## Service Ports

| Service              | Port |
| -------------------- | ---: |
| API Gateway          | 8080 |
| Employee Service     | 8081 |
| Department Service   | 8082 |
| Notification Service | 8083 |
| React Frontend       | 5173 |

## Database Configuration

The project uses separate PostgreSQL databases:

- employee_db
- department_db
- notification_db

Database credentials are configured using environment variables:

- DB_USERNAME
- DB_PASSWORD

## Running the Project

### Prerequisites

- Java
- Maven
- PostgreSQL
- Redis
- Apache Kafka
- Node.js and npm
- Docker (for running infrastructure containers)

### Backend

1. Start PostgreSQL, Redis, and Kafka.
2. Configure the required database environment variables.
3. Run the Department Service.
4. Run the Employee Service.
5. Run the Notification Service.
6. Run the API Gateway.

### Frontend

Navigate to the frontend directory:

```bash
cd front-end
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Open the frontend at:

`http://localhost:5173`

## Project Structure

```text
EmployeeManagementSystem/
├── employee-service/
├── department-service/
├── notification-service/
├── api-gateway/
├── front-end/
├── .gitignore
└── README.md
```

## Author

Developed as a Java Spring Boot microservices project.
