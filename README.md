# Kingdom Rush – JavaFX Tower Defense Game

A desktop tower-defense game inspired by *Kingdom Rush*, built with **Java 21**, **JavaFX**, and an embedded **SQLite** database for accounts and progress. Built with Maven.

## Features

- Login / sign-up system with player accounts stored in a local SQLite database
- Four playable levels (`GameLevelOne` – `GameLevelFour`)
- Multiple hero and unit types: Archer, Wizard, Rider, Artillery, Barracks
- Spell system: Coin, Health, Bomb, and Freeze spells
- In-game shop, player map, and settings pages (built with FXML)
- Background music and sprite animations

## Tech stack

- Java 21
- JavaFX 21 (controls, fxml, media)
- Maven (with the Maven Wrapper, `mvnw` / `mvnw.cmd`)
- SQLite (JDBC via `sqlite-jdbc`) — no separate database server needed

## Getting started

### 1. Prerequisites

- JDK 21+
- (Optional) IntelliJ IDEA — the project has `.idea` metadata support out of the box

That's it — SQLite is an embedded, file-based database, so there's no server to install or configure.

### 2. (Optional) Run the setup script

If you're not sure whether Java is installed correctly, run the setup script for your OS — it checks for a JDK 21+, helps you install one if it's missing, and pre-downloads the project's dependencies:

```bash
# Windows (PowerShell)
./setup.ps1

# macOS / Linux
./setup.sh
```

> Note: unlike Python's `venv`, this isn't a virtual environment — Java/Maven dependencies are already isolated per-project automatically. This script just checks your JDK install and warms up the Maven cache.

### 3. Run the game

```bash
./mvnw clean javafx:run
```

(On Windows: `mvnw.cmd clean javafx:run`)

On first launch, the app creates a `data/kingdomrush.db` SQLite file next to the project (git-ignored) and sets up the `player` table automatically — no manual database setup required.

## Project structure

```
src/main/java/com/example/game/
├── HelloApplication.java     # entry point, DB connection
├── SettingPage.java
├── controller/DataBase.java  # all DB queries
├── model/                    # Hero, Player, Spells, Tower, enemy units, etc.
└── view/                     # Game levels, Login/SignUp, Shop, Map

src/main/resources/
├── com/example/game/*.fxml   # UI layouts for each screen
├── images/                    # UI art, icons, menu backgrounds
└── Walking/                   # unit sprite animation frames
```

## Notes

- This project was originally developed as a university/course assignment.
- Passwords are currently stored as plain text in the database — fine for a local class project, but not something to reuse for anything handling real user data.

## License

No license has been chosen yet — all rights reserved by default. Add a `LICENSE` file (e.g. MIT) if you want others to be able to reuse this code.
