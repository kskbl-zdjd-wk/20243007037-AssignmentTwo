# Whack-a-Mole Android Application

COMPX202/Y05853 Assignment Two implementation for student **20243007037**.

The application is written in Java and follows the supplied XML layout
diagrams, screenshots, UML state diagram and UML class diagram.

## Features

- `MainActivity` entry screen with **Play Game** and **Leaderboard** actions.
- `GameActivity` with a 3 x 3 board, 30-second countdown, random moles,
  anti-double-scoring checks and live score updates.
- `PlayerActivity` for entering a name and choosing one of six coloured mole
  avatars after the game.
- `LeaderboardActivity` showing the best five results in descending score
  order.
- In-memory Singleton `Leaderboard`, retaining five `Player` results.
- Input validation for an empty player name or an unselected avatar.

## Main Classes

| Class | Responsibility |
|---|---|
| `Mole` | Associates a hole index and `ImageView` with visibility state |
| `Player` | Immutable name, avatar drawable and score |
| `Leaderboard` | Singleton storage for the top five players |
| `GameLogic` | Mole timing, scoring, countdown and game-over navigation |
| `MainActivity` | Opens the game or leaderboard |
| `GameActivity` | Hosts the gameplay screen and creates `GameLogic` |
| `PlayerActivity` | Validates and submits the completed result |
| `LeaderboardActivity` | Populates the five leaderboard rows |

## Project Configuration

- Language: Java 17
- Gradle Wrapper: 9.6.0
- Android Gradle Plugin: 9.4.1
- Compile SDK: Android 36.1
- Minimum SDK: 23
- Target SDK: 34
- UI: XML layouts, AppCompat and Material Components

## Build and Test

From the project root on Windows:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
```

The debug APK is written to:

```text
app\build\outputs\apk\debug\app-debug.apk
```

## Game Rules

1. A game lasts 30 seconds and shows a countdown and current score.
2. One of the nine holes is selected at random every second.
3. Tapping the visible mole adds one point and hides that mole immediately.
4. Tapping an empty hole, or tapping a mole after it has been scored, adds
   nothing.
5. When time expires the final score is passed to `PlayerActivity`.
6. The player enters a name, selects an avatar colour and submits the result.
7. The leaderboard keeps only the highest five scores for the current app
   process.

