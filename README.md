# Enterprise Order and Payment Management System

## Tech Stack
- Java 17
- Spring Boot
- Spring Security (JWT)
- PostgreSQL
- Docker
- Maven

## Features
- User Authentication (JWT)
- Order Creation
- Payment Processing
- Role-based Authorization

## API Endpoints
### Auth
POST /api/auth/login

### Orders
GET /api/orders
POST /api/orders

## How to Run
1. Clone repository
2. Configure application.yml
3. Run using:
   mvn spring-boot:run