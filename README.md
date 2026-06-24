CatsApp 🐱

A modular Android application built with Kotlin and Jetpack Compose that lets users browse cat breeds, view detailed information, and manage authentication (login, registration, password reset) — including deep link support for auth flows.

Features


Browse a searchable catalog of cat breeds
View detailed information for each breed
Authentication flow: Login, Register, Forgot Password, Reset Password
Account management screen
Deep linking support (e.g. login and reset-password links open the correct screen with full back-stack reconstruction)
Bottom navigation with conditional visibility based on auth state
Snackbar-based user notifications


Tech Stack


Kotlin 2.2.0
Jetpack Compose (BOM 2026.03.01) + Material 3
Navigation 3 (androidx.navigation3 1.1.1) — type-safe navigation with custom deep link matching
Hilt 2.57 — dependency injection (via KSP)
Retrofit 3.0.0 + OkHttp 5.1.0 — networking, with retrofit2-kotlinx-serialization-converter for JSON parsing
kotlinx.serialization 1.7.3 — NavKey serialization, deep link decoding, and network DTOs
Coil 3 — image loading (coil-compose + coil-network-okhttp)
DataStore Preferences 1.2.1 — local key-value persistence
Coroutines & Flow (plus LiveData/runtime-livedata in some ViewModels)
Kotlin Parcelize & KSP


Testing


JUnit 4 & AndroidX JUnit
MockK 1.13.10
AssertJ 3.25.1
kotlinx-coroutines-test 1.9.0
Espresso 3.6.1


Architecture

The project follows a multi-module, feature-based architecture:

CatsApp
├── app/                     # Application module, navigation host, DI wiring
├── core/
│   ├── common/              # Shared utilities
│   ├── deeplink/            # NavKey definitions, deep link matching/decoding
│   ├── designsystem/        # Shared Compose components (BreedCard, Snackbar, BottomNav, etc.)
│   ├── network/             # Networking layer
│   ├── persistence/         # Local storage
│   ├── texts/               # String resources
│   └── tracking/            # Analytics/tracking
└── feature/
├── authentication/      # Login, Register, Forgot/Reset Password, Account
│   └── data / domain / route / ui
└── breeds/               # Catalog & Breed Details
└── data / domain / route / ui

Each feature module exposes its screens through a route package (e.g. CatalogRoute, DetailsRoute), keeping navigation wiring (MainNavHost) decoupled from screen implementation. Each feature follows a clean separation of data, domain, and ui layers, with ViewModels exposing UI state consumed by stateless @Composable screens.

Navigation & Deep Linking

Navigation is built on Navigation 3, using a NavBackStack<NavKey> driven by entryProvider. Deep links are resolved via a custom DeepLinkMatcher/DeepLinkRequest pipeline that:


Matches an incoming Uri against a list of deepLinkPatterns
Decodes the matched key with KeyDecoder
Reconstructs a synthetic back stack (buildBackStack) so the app opens with correct navigation history (e.g. opening a reset-password link surfaces it on top of Login → Account → Catalog)


Getting Started

Prerequisites


Android Studio (latest stable)
JDK 17+
Min SDK / Target SDK: see app/build.gradle.kts


Setup


Clone the repository:


bash   git clone <repo-url>
cd CatsApp


Add your google-services.json to app/ (already present in this repo for local development).
Add any required values to local.properties (API keys, base URLs, etc.).
Open the project in Android Studio and let Gradle sync.


Build & Run

bash./gradlew assembleDebug

Or simply run the app configuration from Android Studio.

Running Tests

bash./gradlew test

Unit tests are located under each module's src/test (using JUnit 4, MockK, and AssertJ), with instrumentation tests under src/androidTest (see feature/authentication).

CI/CD

This project uses Azure Pipelines (azure-pipelines.yml) for continuous integration.