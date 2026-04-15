# Entry Level Java Challenge

## 🚀 Overview
This project is a Spring Boot REST API for managing employees.

## ⚙️ Tech Stack
- Java
- Spring Boot
- Gradle

## 📌 Endpoints

### Get all employees
GET /api/v1/employee

### Get employee by UUID
GET /api/v1/employee/{uuid}

### Create employee
POST /api/v1/employee

## 🧪 Sample Request

POST /api/v1/employee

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

## ▶️ Run Project

```bash
./gradlew bootRun
