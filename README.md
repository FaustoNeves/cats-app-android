# 🐱 Cats API — Backend (Kotlin + Spring Boot)

## 🚀 Overview

Cats API is a backend application built with **Kotlin** and **Spring Boot**, designed using a **modular monolith architecture**.

The system provides:

- JWT-based authentication
- Email verification & password recovery
- Public API for cat breeds and details
- Mobile-ready deep link integration

It is fully containerized and supports both **development** and **production** environments.

---

## 🧱 Architecture

This project follows a **modular monolith** approach:

- **Feature modules**: `auth`, `cats`
- **Shared modules**: `common`, `security`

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

- Separation of concerns (controller → service → DTO)
- Feature-based modularization
- Centralized cross-cutting concerns (security, errors)
- Avoids premature microservices complexity

---

## 🔌 API

### Base URL

```
/api/v1
```

---

### 🔐 Auth (`/auth`)

| Method | Endpoint               | Description                  |
|--------|------------------------|------------------------------|
| POST   | `/register`            | Register new user            |
| POST   | `/login`               | Authenticate and receive JWT |
| GET    | `/verify`              | Verify email via token       |
| POST   | `/resend-verification` | Resend verification email    |
| POST   | `/forgot-password`     | Request password reset       |
| POST   | `/reset-password`      | Reset password               |

---

### 🐱 Cats (`/cats`)

| Method | Endpoint                    | Description                |
|--------|----------------------------|----------------------------|
| GET    | `/breeds`                   | Get all breeds             |
| GET    | `/breeds/search?name=`      | Search breed by name       |
| GET    | `/breeds/details/{breedId}` | Get breed details + images |

---

## 🔒 Security

- JWT-based authentication
- Stateless architecture
- Custom `JwtAuthenticationFilter`

### Public Endpoints

```
/api/v1/auth/**
/api/v1/cats/**
/actuator/health
```

### Protected Endpoints

All other routes require:

```
Authorization: Bearer <token>
```

---

## 🔁 Authentication & Verification Flow

### Email Verification (Mobile-ready)

1. User registers
2. Backend generates verification token
3. Email link is created using a **public URL**
4. User opens link on mobile/browser:

```
https://<public-url>/api/v1/auth/verify?token=XYZ
```

5. Backend validates token
6. Backend redirects to a **deep link**:

```
catsapp://auth/verification-success
```

### Possible Outcomes

- `verification-success`
- `verification-expired`
- `verification-invalid`
- `verification-error`

---

## 🔗 Deep Link Strategy

The backend uses **redirect-based deep linking**:

```kotlin
response.sendRedirect("catsapp://auth/verification-success")
```

### Why this approach?

- Works seamlessly with mobile apps
- Decouples backend from frontend UI
- Allows flexible handling of outcomes in the app

---

## ⚙️ Environments

The application uses **Spring Profiles**:

| Profile | Purpose                      |
|--------|------------------------------|
| `dev`  | Local development + testing  |
| `prod` | Production deployment        |

---

## 🧪 Development Environment

### Features

- In-memory **H2 database**
- Hibernate auto schema update
- Flyway disabled
- H2 console enabled (`/h2-console`)
- **DevEmailService (no SMTP dependency)**

### Email Behavior (Important)

In development:

- Emails are **not sent**
- Links are printed to console logs

Example:

```
https://<ngrok-url>/api/v1/auth/verify?token=XYZ
```

👉 Copy this link and open it on a **mobile device** to test the full flow.

---

### Public Access via ngrok

To test real-world flows (mobile + deep links):

```bash
ngrok http 8080
```

Then set:

```
app.base-url=https://your-ngrok-url.ngrok-free.dev
```

---

### Run

```bash
docker-compose -f docker-compose.dev.yml up --build
```

---

## 🚀 Production Environment

### Includes

- PostgreSQL
- Flyway migrations
- Nginx reverse proxy
- SMTP email service

### Run

```bash
docker-compose -f docker-compose.prod.yml up --build
```

### Services

- `catsapi` → Backend
- `postgres` → Database
- `nginx` → Reverse proxy (port 80)

---

## 🗄️ Database

### Technology

- PostgreSQL (prod)
- H2 (dev)
- Flyway for migrations

---

### Migration History

#### V1 — Users Table

- id, email, password

#### V2 — Email Verification

- verified
- verification_token
- verification_token_expires_at

#### V3 — Password Reset

- reset_password_token
- reset_password_token_expires_at

---

## 🔐 Configuration

### Files

- `application.properties` → base config
- `application-dev.properties`
- `application-prod.properties`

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

- Single container (app)
- Exposes port `8080`

### Prod

- Multi-container:
  - App
  - PostgreSQL
  - Nginx

---

## 🌐 Networking (Important for Mobile Development)

### Emulator

```
http://10.0.2.2:8080
```

- Special alias to host machine
- Works only on Android emulator

---

### Real Device

```
http://<your-local-ip>:8080
```

- Requires same Wi-Fi network

---

### Public Access (Recommended)

```
https://<ngrok-url>
```

- Works on any device
- Required for email verification flows

---

## ✉️ Email

### Dev

- Console-based (no SMTP)
- Fast and reliable for testing

### Prod

- SMTP-based (e.g., Gmail or provider)

---

## 🧠 Key Engineering Decisions

- Modular monolith over microservices (simplicity + scalability)
- JWT stateless authentication
- Redirect-based deep link integration
- Environment-based configuration
- Dev email simulation (no external dependency)
- Dockerized deployment

---

## 🔮 Future Improvements

- App Links (replace custom scheme)
- JWT auto-login after verification
- Rate limiting for auth endpoints
- HTML email templates
- Observability (logs + metrics)

---

## ⚠️ Notes

- Do not commit real `.env` values
- Use `.env.example` for sharing config
- Rotate secrets regularly
- Dev environment uses **simulated email (console logs)**

---

## 📌 Context Summary (For AI / Quick Understanding)

- Kotlin + Spring Boot backend
- Modular monolith (auth, cats, security, common)
- JWT authentication (stateless)
- Email verification + password reset flows
- Redirect-based deep links for mobile
- Dev: H2 + console email + ngrok
- Prod: PostgreSQL + Flyway + Nginx + SMTP
- Dockerized (dev & prod)
- REST API under `/api/v1`