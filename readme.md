# Entry Level Java Challenge

Hi,  
This is my solution for the Entry Level Java Challenge.

I built a simple REST API using Spring Boot that allows basic employee management. The goal was to keep the implementation clean and follow a standard layered architecture (Controller → Service → Repository).

---

## What this project does

The API supports:

- Creating a new employee  
- Fetching all employees  
- Fetching a specific employee by UUID  

The data is stored in-memory using a HashMap, so no database setup is required.

---

## Tech Stack

- Java  
- Spring Boot  
- Gradle  

---

## API Endpoints

### Get all employees
GET /api/v1/employee

### Get employee by UUID
GET /api/v1/employee/{uuid}

### Create employee
POST /api/v1/employee

---

## Sample Request

POST /api/v1/employee

```json
{
  "firstName": "Krish",
  "lastName": "Raj",
  "fullName": "Krish Raj",
  "age": 22,
  "salary": 50000,
  "jobTitle": "Software Engineer",
  "email": "krish@gmail.com",
  "contractHireDate": "2024-01-01T00:00:00Z"
}
```

