# Cats 🐱

Modern Android application built to showcase scalable architecture, current Android best practices, and production-ready engineering.

Cats consumes a custom backend service that integrates with TheCatAPI, allowing the mobile app to evolve independently while following a real-world client/server architecture.

## Purpose

This project was created with two goals:

1. Build a real Android app intended for production release.
2. Demonstrate strong Android engineering practices through a modern codebase.

The priority is not viral growth, but quality software architecture, maintainability, and practical use of modern Android technologies.

---

## Tech Stack

* Kotlin
* Jetpack Compose
* MVVM Architecture
* Multi-module Gradle setup
* Kotlin Coroutines
* Kotlin Flow
* Dagger Hilt
* Retrofit
* OkHttp
* Coil

---

## Architecture

This project follows **MVVM** with **feature-based modularization** to support scalability and clean separation of concerns.

### Modules

```text id="r8p0a2"
:app

:core
  :common
  :designsystem
  :network
  :persistence
  :texts
  :tracking

:feature
  :authentication
  :breeds
```

### Why modularization?

* Better code organization
* Clear dependency boundaries
* Easier maintenance
* Scalable feature growth
* Faster long-term development workflow
* Cleaner architecture for production apps

---

## Networking Layer

Cats uses a dedicated backend that consumes TheCatAPI.

On Android, networking is built with:

* Retrofit for API contracts
* OkHttp for HTTP client behavior
* Structured data flow with Coroutines and Flow

This setup keeps the app maintainable and ready for future expansion.

---

## UI Layer

Built with **Jetpack Compose** using a modular design system approach.

Images are loaded efficiently using Coil.

Focus areas:

* Reactive UI state
* Reusable components
* Clean screen architecture
* Modern Android UI patterns

---

## Dependency Injection

Uses Dagger Hilt for scalable dependency management across modules.

Benefits:

* Testable architecture
* Cleaner constructors
* Centralized dependency graph
* Easier module integration

---

## Current Focus

* Production readiness
* UI/UX polish
* Performance improvements
* Feature expansion
* Testing quality
* CI/CD evolution

---

## Why This Project Matters

Cats is less about cats—and more about building Android software the right way.

It demonstrates:

* Real project structure
* Engineering maturity
* Modern Android practices
* Scalable architecture
* Production mindset

---

## Author

Built by Fausto Neves Kina.