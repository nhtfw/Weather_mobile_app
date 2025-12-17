# Weather Forecast Android App

## Introduction

This is an **Android application** developed using **Kotlin** and **Jetpack Compose**. The app allows users to:

* View the **current weather** at their location
* View the **6-day weather forecast**

The application uses the **OpenWeather API** to retrieve weather data and **Google Play Services** to determine the user’s location.

---

## Features

* Automatically retrieves the **current location** using Google Play Services (Fused Location Provider)
* Displays current weather information: temperature, humidity, wind speed, and weather description
* Shows a **6-day weather forecast**
* Fetches and updates weather data from a remote API
* User interface built entirely with **Jetpack Compose**
* Designed as a **single-page application**

---

## Technologies Used

* **Language:** Kotlin
* **UI:** Jetpack Compose
* **Architecture:** UI Layer – Data Layer
* **Location:** Google Play Services (Fused Location Provider)
* **Networking:** Retrofit + Gson Converter
* **Asynchronous:** Kotlin Coroutines & Flow
* **Weather API:** OpenWeather API

---

## System Requirements

* Android 8.0 (API 26) or higher
* Location permission enabled (GPS / Network)
* Internet connection

---

## Project Structure

```
com.example.weatherapp
│
├── customui        # Custom-built composable UI components
├── data            # Repository and data models
├── network         # Retrofit API services
├── screens         # Application screens (single-page app)
├── ui.theme        # Auto-generated colors, themes, typography
├── utils           # Custom fonts, environment variables, helpers, constants
```

---

## Architecture Overview

The project follows a **UI Layer – Data Layer** architecture to ensure clear separation of concerns, maintainability, and scalability.

### UI Layer

* Includes: `screens`, `customui`, `ui.theme`
* Responsibilities:

  * Render UI using Jetpack Compose
  * Observe and display state from ViewModel
  * Does not directly handle API or data-fetching logic

### Data Layer

* Includes: `data`, `network`, `utils`
* Responsibilities:

  * Communicate with OpenWeather API via Retrofit
  * Handle data models and mapping
  * Repositories provide data to the UI Layer

### Data Flow

```
UI (Compose) → ViewModel → Repository → API Service
```

---

## UI Preview

* Screen displaying current weather based on user location
* Screen displaying 6-day weather forecast

---

## Notes

* This project is intended for **learning and practicing Jetpack Compose**
* The application does not focus on complex navigation or multi-screen flows

---

## Author

* Thắng Nguyễn Hữu
* Android Developer (Kotlin / Jetpack Compose)

---

Thank you for checking out this project.
