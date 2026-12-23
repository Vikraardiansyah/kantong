# Kantong

Kantong is a personal expense tracker that I'm building while learning native Android development with Kotlin and Jetpack Compose. It started as a command-line program (see `cli/`) and is growing into a full Android app that I plan to release on Google Play.

## Status: v0.8

- Add an expense with a name, category, and amount
- Browse expenses by month and delete them
- See the total per category for each month
- Data is stored on the device with Room
- Light and dark themes, with dynamic color on Android 12+

Built with Kotlin, Jetpack Compose, Material 3, Navigation Compose, Coroutines and Flow, Room, and Hilt.

## Architecture

```mermaid
flowchart TD
    subgraph UI["UI layer"]
        Screens["Screens (List, Add, Summary)"]
        VM["KantongViewModel"]
    end

    subgraph Data["Data layer"]
        Repo["ExpenseRepository"]
        Dao["ExpenseDao"]
        Db["KantongDatabase"]
    end

    Screens -->|"add(), delete()"| VM
    VM -->|"StateFlow"| Screens
    VM -->|"add(), delete()"| Repo
    Repo -->|"Flow"| VM
    Repo -->|"insert(), delete()"| Dao
    Dao -->|"Flow"| Repo
    Dao --> Db
```

## Run

Open the project in Android Studio and press Run. It needs Android 8.0 (API 26) or newer.

To run the original command-line version:

```
kotlinc cli/Kantong.kt -include-runtime -d kantong.jar
java -jar kantong.jar
```

## Roadmap

- v0.9–0.11: live exchange rates, offline-first, charts
- v1.0: tested, CI, released on Google Play
