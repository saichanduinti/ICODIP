 ICODIP – Enterprise Workflow Platform (Backend)

 📌 Project Overview

ICODIP is an enterprise-grade backend platform built using Spring Boot that demonstrates:

* JWT-based Authentication & Authorization
* Role-based access control (ADMIN / USER)
* Workflow Engine (state machine, approvals, transitions)
* Audit & workflow history
* REST APIs designed for frontend integration (React)

This project is NOT a simple CRUD app.
It implements business workflows with approvals.



 🏗️ Technology Stack

| Layer      | Technology                  |
| ---------- | --------------------------- |
| Language   | Java 17                     |
| Framework  | Spring Boot 3.x             |m
| Security   | Spring Security + JWT       |
| ORM        | Spring Data JPA / Hibernate |
| Database   | MySQL                       |
| Build Tool | Maven                       |
| Frontend   | React (separate repo)       |



 📂 Project Structure


ICODIP
├── auth
│   ├── AuthController
│   ├── AuthService
│   └── LoginRequest
├── security
│   ├── JwtFilter
│   ├── JwtUtil
│   ├── SecurityConfig
│   └── UserDetailsServiceImpl
├── users
│   ├── UserEntity
│   ├── RoleEntity
│   └── UserRepository
├── workflow
│   ├── WorkflowController
│   ├── WorkflowService
│   ├── WorkflowEngine
│   ├── WorkflowInstanceEntity
│   ├── WorkflowHistoryEntity
│   ├── repositories
│   └── enums
│       └── WorkflowStatus
├── exception
│   └── GlobalExceptionHandler
└── PlatformApplication.java


🔐 Authentication & Authorization

 Login


POST /auth/login


Request

json
{
  "username": "admin",
  "password": "admin123"
}


Response

json
{
  "token": "JWT_TOKEN_HERE"
}


JWT Usage

Every secured API requires:


Authorization: Bearer <JWT_TOKEN>



👤 Roles

| Role       | Description                  |
| ---------- | ---------------------------- |
| ROLE_ADMIN | Can approve/reject workflows |
| ROLE_USER  | Can create workflows         |


 🔄 Workflow Engine (Core Feature)

 Workflow States

CREATED → REVIEW → APPROVED / REJECTED


Role-Based Transitions

| From    | To       | Allowed Role |
| ------- | -------- | ------------ |
| CREATED | REVIEW   | USER         |
| REVIEW  | APPROVED | ADMIN        |
| REVIEW  | REJECTED | ADMIN        |

All transitions are validated via `WorkflowEngine`.


 📌 Workflow APIs

 1️⃣ Create Workflow


POST /api/workflow/create?ref=REQ-1001


* Requires authentication
* Status starts as `CREATED`


2️⃣ Move Workflow (Approve / Reject)


POST /api/workflow/{id}/move?status=APPROVED


OR


POST /api/workflow/{id}/move?status=REJECTED


* Transition rules enforced
* History saved automatically

 🗂 Workflow History

Every state change is stored in `workflow_history` table:

* Old Status
* New Status
* Performed By
* Timestamp

This provides full audit traceability.


🧩 Database Tables (Important)


users
roles
user_roles
workflow_instance
workflow_history


🌐 Frontend Integration

 CORS Configuration

Backend allows frontend calls from:

http://localhost:3000

 Frontend → Backend Flow

1. Frontend logs in → receives JWT
2. JWT stored in localStorage
3. JWT sent in Authorization header
4. Backend validates JWT via `JwtFilter`



▶️ How to Run Backend

1️⃣ Configure Database

Update `application.yml`:

yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/icodip
    username: root
    password: root


2️⃣ Build & Run

bash
mvn clean install
mvn spring-boot:run


Backend runs on:


http://localhost:8080


 🧪 Testing (Postman)

1. Login → get JWT
2. Set Authorization header
3. Call workflow APIs

 ✅ Completed Features

✔ JWT Authentication
✔ Role-Based Authorization
✔ Workflow Engine
✔ Approval Transitions
✔ Workflow History
✔ Exception Handling
✔ Frontend-Ready APIs


 🚧 Future Enhancements

* Multi-level approvals
* Dynamic workflow configuration
* Notification service
* Dashboard APIs


📌 Final Note

This backend demonstrates enterprise backend design principles, not CRUD:

* Business rules
* Authorization logic
* Workflow state machine
* Audit trail
