# 🐱 Cats API — Backend (Kotlin + Spring Boot)

## 🚀 Overview

Cats API is a backend application built with **Kotlin** and **Spring Boot**, designed using a **modular monolith architecture**.

The system provides:

* Authentication (JWT-based)
* Email verification & password recovery
* Public API for cat breeds and details

It is fully containerized and supports both **development** and **production** environments.

---

## 🧱 Architecture

This project follows a **modular monolith** approach:

* **Feature modules**: `auth`, `cats`
* **Shared modules**: `common`, `security`

### Structure

```
com.catsapi
├── auth        → Authentication & user flows
├── cats        → Domain-specific (cats data)
├── common      → Shared utilities & configs
├── security    → JWT + Spring Security
└── Application → Entry point
```

### Design Principles

* Separation of concerns (controller → service → DTO)
* Feature-based modularization
* Centralized cross-cutting concerns (security, errors)
* Avoids premature microservices complexity

---

## 🔌 API

### Base URL

```
/api/v1
```

---

### 🔐 Auth (`/auth`)

| Method | Endpoint               | Description                  |
| ------ | ---------------------- | ---------------------------- |
| POST   | `/register`            | Register new user            |
| POST   | `/login`               | Authenticate and receive JWT |
| GET    | `/verify`              | Verify email via token       |
| POST   | `/resend-verification` | Resend verification email    |
| POST   | `/forgot-password`     | Request password reset       |
| POST   | `/reset-password`      | Reset password               |

---

### 🐱 Cats (`/cats`)

| Method | Endpoint                    | Description                |
| ------ | --------------------------- | -------------------------- |
| GET    | `/breeds`                   | Get all breeds             |
| GET    | `/breeds/search?name=`      | Search breed by name       |
| GET    | `/breeds/details/{breedId}` | Get breed details + images |

---

## 🔒 Security

* **JWT-based authentication**
* **Stateless architecture**
* Custom `JwtAuthenticationFilter`

### Public Endpoints

```
/api/v1/auth/**
/api/v1/cats/**
/actuator/health
```

### Protected Endpoints

All other routes require a valid JWT:

```
Authorization: Bearer <token>
```

---

### 🔁 Authentication Flow

1. User registers
2. Email verification token is sent
3. User verifies email
4. User logs in → receives JWT
5. JWT used for authenticated requests

---

## ⚙️ Environments

The application uses **Spring Profiles**:

| Profile | Purpose           |
| ------- | ----------------- |
| `dev`   | Local development |
| `prod`  | Production        |

---

## 🧪 Development Environment

* In-memory **H2 database**
* Hibernate auto schema update
* Flyway disabled
* H2 console enabled (`/h2-console`)

### Run

```bash
docker-compose -f docker-compose.dev.yml up --build
```

---

## 🚀 Production Environment

Includes:

* **PostgreSQL**
* **Flyway migrations**
* **Nginx reverse proxy**

### Run

```bash
docker-compose -f docker-compose.prod.yml up --build
```

### Services

* `catsapi` → Backend
* `postgres` → Database
* `nginx` → Reverse proxy (port 80)

---

## 🗄️ Database

### Technology

* PostgreSQL (prod)
* H2 (dev)
* Flyway for migrations

---

### Migration History

#### V1 — Users Table

* id, email, password

#### V2 — Email Verification

* verified
* verification_token
* verification_token_expires_at

#### V3 — Password Reset

* reset_password_token
* reset_password_token_expires_at

---

## 🔐 Configuration

### Files

* `application.properties` → base config
* `application-dev.properties`
* `application-prod.properties`

---

### Strategy

* Dev → flexible, fast iteration
* Prod → strict, controlled, secure

---

### Environment Variables

```
POSTGRES_PASSWORD=
JWT_SECRET=
MAIL_USERNAME=
MAIL_PASSWORD=
```

---

## 🐳 Docker

### Dev

* Single container (app)
* Exposes port 8080

### Prod

* Multi-container:

    * App
    * PostgreSQL
    * Nginx

---

## 🌐 Reverse Proxy

Production uses **Nginx** to:

* Route HTTP traffic
* Expose port 80
* Forward requests to backend

---

## ✉️ Email

SMTP (Gmail) is used for:

* Email verification
* Password reset

---

## 🧠 Key Engineering Decisions

* Modular monolith over microservices (simplicity + scalability)
* JWT stateless auth (industry standard)
* Flyway for safe DB evolution
* Environment-based configuration
* Dockerized deployment

---

## ⚠️ Notes

* Do not commit real `.env` values
* Use `.env.example` for sharing config
* Rotate secrets regularly

---

## 📌 Context Summary (For AI / Quick Understanding)

* Kotlin + Spring Boot backend
* Modular monolith (auth, cats, security, common)
* JWT authentication (stateless)
* Email verification + password reset flows
* Dev: H2, no Flyway
* Prod: PostgreSQL + Flyway + Nginx
* Dockerized (dev & prod)
* REST API under `/api/v1`

---