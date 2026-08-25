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

### 2. Run the game

```bash
./mvnw clean javafx:run
```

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


---

## نسخه فارسی (Persian)

# Kingdom Rush – بازی تاور دیفنس با JavaFX

یک بازی دسکتاپ تاور دیفنس الهام‌گرفته از بازی *Kingdom Rush*، ساخته شده با **Java 21**، **JavaFX** و پایگاه داده تعبیه‌شده **SQLite** برای ذخیره‌سازی حساب‌های کاربری و پیشرفت بازی. این پروژه با Maven ساخته شده است.

## قابلیت‌ها

- سیستم ورود / ثبت‌نام با حساب‌های کاربری ذخیره‌شده در پایگاه داده محلی SQLite
- چهار مرحله قابل بازی (`GameLevelOne` تا `GameLevelFour`)
- انواع مختلف قهرمانان و واحدها: کماندار، جادوگر، سوارکار، توپخانه، پادگان
- سیستم طلسم‌ها (Spells): طلسم سکه، طلسم سلامتی، طلسم بمب و طلسم یخ‌زدگی
- فروشگاه درون‌بازی، نقشه بازیکن و صفحات تنظیمات (ساخته شده با FXML)
- موسیقی پس‌زمینه و انیمیشن‌های اسپرایت

## تکنولوژی‌های استفاده شده

- Java 21
- JavaFX 21 (کنترل‌ها، fxml، media)
- Maven (به همراه Maven Wrapper، `mvnw` / `mvnw.cmd`)
- SQLite (JDBC از طریق `sqlite-jdbc`) — نیازی به سرور پایگاه داده جداگانه نیست

## نحوه اجرا

### ۱. پیش‌نیازها

- JDK 21 یا بالاتر
- (اختیاری) IntelliJ IDEA — پروژه به‌صورت آماده از متادیتای `.idea` پشتیبانی می‌کند

همین! SQLite یک پایگاه داده مبتنی بر فایل است، بنابراین نیازی به نصب یا پیکربندی سرور جداگانه ندارید.

### ۲. اجرای بازی


```bash
./mvnw clean javafx:run
```

## ساختار پروژه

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
## نکته
این پروژه در اصل به عنوان تکلیف/پروژه دانشگاهی توسعه داده شده است.
