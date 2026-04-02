# Course Registration System

A full-stack **Course Registration System** built using **Spring Boot**, **React.js**, and **MySQL**.  
This project allows students to browse available courses and register for them, while admins can manage courses and monitor enrollments.

## Features

### Student
- Register and log in
- View all available courses
- Enroll in courses
- View enrolled courses
- Prevent duplicate course registration
- Validation for course availability

### Admin
- Add new courses
- Update course details
- Delete courses
- View all students
- Monitor course enrollments
- Manage course capacity and availability

## Tech Stack

### Frontend
- React.js
- Axios
- HTML
- CSS
- JavaScript

### Backend
- Spring Boot
- Spring Data JPA
- Hibernate
- REST APIs

### Database
- MySQL

## Architecture

This project follows a **layered architecture**:

- **Controller Layer** – Handles HTTP requests and responses
- **Service Layer** – Contains business logic
- **Repository Layer** – Handles database operations
- **Entity Layer** – Represents database tables

## Modules

- User Authentication
- Course Management
- Student Enrollment
- Admin Dashboard
- Validation and Error Handling

## Database Design

The system uses a relational database with multiple connected tables such as:

- Users
- Students
- Admin
- Courses
- Enrollments
- Departments / Categories (optional, based on your design)

## API Highlights

This project includes **15+ REST APIs** for:

- User registration and login
- Course creation
- Course update and deletion
- Fetching all courses
- Student enrollment
- Viewing enrolled courses
- Managing users and enrollments

## Project Structure

```bash
course-registration-system/
│
├── backend/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   └── resources/
│
├── frontend/
│   ├── src/
│   ├── components/
│   ├── pages/
│   └── services/
│
└── README.md
