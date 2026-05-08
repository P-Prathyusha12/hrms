# HRMS Backend System (Human Resource Management System)

A comprehensive backend REST API system for managing Human Resource operations including employee management, attendance tracking, leave management, and payroll processing.

## 📋 Table of Contents

- [Technologies Used](#technologies-used)
- [Features](#features)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Database Configuration](#database-configuration)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [API Testing Examples](#api-testing-examples)
- [Project Structure](#project-structure)
- [Error Handling](#error-handling)
- [Swagger Documentation](#swagger-documentation)
- [Common Issues & Solutions](#common-issues--solutions)

## 🛠️ Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Core programming language |
| Spring Boot | 3.3.2 | Application framework |
| Spring Data JPA | - | Database ORM |
| Spring Security | - | Authentication (currently disabled) |
| Spring Web MVC | - | REST API endpoints |
| MySQL | - | Relational Database |
| Lombok | - | Boilerplate code reduction |
| ModelMapper | 3.2.0 | Object mapping |
| Swagger (OpenAPI) | 2.5.0 | API documentation |
| Maven | - | Build automation |

## ✨ Features

### 1. Department Management
- Create new departments
- View all departments
- View department by ID
- Update department details
- Delete departments

### 2. Employee Management
- Register new employees with unique email
- View all employees
- View employee by ID
- Update employee information
- Delete employees
- Prevent duplicate email registration

### 3. Attendance Tracking
- Mark daily attendance (Present/Absent)
- View attendance history by employee
- Date-wise attendance records

### 4. Leave Management
- Apply for leave (default status: PENDING)
- Approve leave requests
- View all leave applications
- Track leave status per employee

### 5. Payroll Processing
- Generate monthly payroll
- Calculate salary based on present days
- Formula: `(Monthly Salary / 30) × Present Days`
- View all payroll records

## 📋 Prerequisites

Before running this project, ensure you have:

- **JDK 17** or higher installed
- **MySQL Server** installed and running
- **Maven** (or use the included Maven wrapper)
- **Postman** or similar tool for API testing (optional)
- **IDE** (Eclipse, IntelliJ IDEA, or VS Code) - optional

## 🚀 Installation & Setup

### Step 1: Clone the Repository

```bash
git clone <your-repository-url>
cd hrms-backend
