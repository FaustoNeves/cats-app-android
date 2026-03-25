# 🐱 Cats App — Android (Kotlin + Jetpack Compose)

## 🚀 Overview

Cats App is a modern Android application built using **Kotlin** and **Jetpack Compose**, designed with a **modular and scalable architecture**.

The app consumes a custom backend API to:

* Browse cat breeds
* View breed details and images
* Handle user authentication (registration, login, etc.)

---

## 🧱 Architecture

The project follows a **multi-module Clean Architecture approach**, separating responsibilities into clear layers and features.

### 📦 Modules

```
app/                → Application entry point

core/
├── common          → Shared utilities (ResultWrapper, helpers)
├── network         → API setup, Retrofit, interceptors
├── designsystem    → UI components, theming
├── texts           → String resources & text handling
├── tracking        → Analytics / logging (if applicable)

feature/
├── authentication  → User authentication flows
└── breeds          → Cat breeds feature
```

---

## 🔀 Feature Structure

Each feature follows a **layered structure**:

```
feature/<feature-name>/
├── data/
│   ├── dto         → API request/response models
│   ├── mapper      → DTO → Domain mapping
│   ├── repository  → Repository implementations
│   └── service     → Retrofit API interfaces
│
├── domain/
│   ├── model       → Business models
│   ├── repository  → Repository contracts
│   └── usecase     → Business logic
│
├── ui/
│   ├── screens     → Compose screens
│   └── components  → UI components
│
└── di              → Dependency injection setup
```

---

## 🎨 UI

* Built entirely with **Jetpack Compose**
* Uses a custom **design system module**
* Follows a **state-driven UI approach**

---

## 🔌 Networking

* **Retrofit** for API communication
* **KotlinX Serialization** for JSON parsing
* Centralized error handling using `safeApiCall`

### Example

```kotlin
safeApiCall {
    api.getBreeds().requireBody()
}
```

---

## 🧠 Data Handling Strategy

### 🐱 Data-driven features (e.g., breeds)

* DTO → Domain mapping
* Used for UI rendering
* Strong separation between layers

### 🔐 Action-driven features (e.g., authentication)

* Minimal abstraction
* No unnecessary domain models
* Focus on success/failure handling

---

## 🔐 Authentication

The app integrates with a backend that provides:

* User registration
* Email verification
* Login (JWT-based, upcoming)

### Register Flow

1. User enters email and password
2. Request sent to backend
3. Backend sends verification email
4. App displays success message

👉 No user data is returned at this stage (by design)

---

## ⚙️ Tech Stack

* Kotlin
* Jetpack Compose
* Coroutines
* Retrofit
* KotlinX Serialization
* Dependency Injection (Hilt/Dagger)
* Modular architecture

---

## 🧪 Error Handling

A custom `ResultWrapper` is used to handle:

* Success
* API errors
* Network errors

---

## 📌 Key Engineering Decisions

* Multi-module architecture for scalability
* Clean Architecture principles (when meaningful)
* Avoid over-engineering for simple flows
* Separation between data-driven and action-driven features
* Centralized networking and error handling

---

## ⚠️ Notes

* DTOs are only used in the data layer
* Domain models are only used when they add value
* Authentication flows are intentionally kept simple
* The app is designed to evolve with backend features (e.g., JWT handling)

---

## 🔮 Future Improvements

* JWT token storage & interceptor
* Offline caching
* Pagination for breeds
* UI state optimization
* Improved error messaging

---

## 📌 Context Summary (For AI / Quick Understanding)

* Android app built with Kotlin + Jetpack Compose
* Multi-module Clean Architecture
* Features: authentication, cat breeds
* Uses Retrofit + KotlinX Serialization
* Data-driven (breeds) vs action-driven (auth) separation
* Backend-driven app (custom API)
* Scalable and production-oriented structure

---
