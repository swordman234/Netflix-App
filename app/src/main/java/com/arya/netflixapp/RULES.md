# Project Rules

## Architecture
- single activity architecture
- Use MVVM
- Repository + use case pattern required
- ViewModel owns UI state and only use case module not repository
- Use offline data first with pagination 50 files, if there is no data, it will fetch to server store to local database then get from local data base

## UseCase Rules
- only contains one function named invoke
- make interface and impl file

## Repository Rules
- contain all function in category
- only repository can access local db
- make interface and impl file

## Kotlin Rules
- Prefer StateFlow
- Avoid GlobalScope
- Use immutable state

## Networking
- Retrofit only
- DTO separated from domain models

## Dependency Injection
- Use Dagger-Hilt
- make use case module viewmodel only
- make repository module singleton

## UI Rules
- XML-based UI
- No business logic inside Fragment

## Database
- Room entities only in data layer

## AI Instructions
Before coding:
1. Search existing implementation
2. Reuse existing patterns
3. Avoid introducing new architecture

## Project Structure
project/
└── app/
    ├── data/
    ├── domain/
    ├── repository/
    ├── useCase/
    ├── di/
    └── ui/
        ├── Activity
        └── splashScreenFragment/
            ├── SplashScreenFragment/
            └── SplashScreenViewModel/
