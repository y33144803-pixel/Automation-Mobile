# Appium Clock Test

A Java-based mobile automation project that uses Appium and Selenium to test Android system and clock interactions on an emulator. The project demonstrates Page Object Model (POM) patterns and automation of user flows in the Android Desk Clock and Settings apps.

## Overview

This repository contains automated test scenarios for Android apps using Appium with Java and Maven. It covers:

- Desk Clock timer flow validation
- Settings navigation and menu interaction
- Reusable page objects for Appium element handling
- External configuration for device and Appium server settings

## Technology Stack

- Java 8
- Maven
- Selenium Java
- Appium Java Client
- JUnit Jupiter
- Android Emulator

## Project Structure

```text
AppiumClockTest/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── BasePage.java
│   │   │       ├── ClockPage.java
│   │   │       ├── Main.java
│   │   │       ├── SettingsMenu.java
│   │   │       ├── SettingsPage.java
│   │   │       └── utils/
│   │   │           └── PropertyReader.java
│   │   └── resources/
│   │       └── config.properties
│   └── test/
│       └── java/
│           ├── ClockTest.java
│           └── SettingsTest.java
├── .gitignore
└── README.md
```

## Prerequisites

Before running the tests, make sure the following are installed and configured:

1. Java JDK 8+
2. Maven
3. Android Studio with an emulator running
4. Appium Server installed and started
5. An Android device or emulator available at the configured Appium URL

## Appium Configuration

The application settings are defined in `src/main/resources/config.properties`.

```properties
appium.url=http://127.0.0.1:4723/wd/hub
platform.name=Android
platform.version=9.0
device.name=emulator-5554
automation.name=UiAutomator2
clock.package=com.google.android.deskclock
clock.activity=com.android.deskclock.DeskClock
settings.package=com.android.settings
settings.activity=com.android.settings.Settings
```

Update these values to match your local emulator or device.

## Running the Tests

1. Start the Android emulator.
2. Start the Appium server.
3. From the project root, run:

```bash
mvn test
```

You can also run a specific test class:

```bash
mvn test -Dtest=ClockTest
mvn test -Dtest=SettingsTest
```

## Test Coverage

### Clock Automation
The `ClockTest` and `ClockPage` classes validate basic Desk Clock flows such as:

- opening the timer screen
- entering a time value
- starting the timer
- verifying the app responds correctly

### Settings Automation
The `SettingsTest` and `SettingsPage` classes validate:

- navigating app menus using an enum-based menu model
- scrolling through settings if needed
- opening the "About emulated device" page

## Page Object Model

The project uses a reusable page-object structure:

- `BasePage` contains shared Appium utilities such as waiting, tapping, and swiping
- `ClockPage` defines interactions for the clock app
- `SettingsPage` defines interactions for the Android Settings app
- `SettingsMenu` stores menu values used by the tests

## Notes

This project is intended as a learning and demonstration project for Appium mobile automation in Java. It is suitable for educational use and for extending with additional Android app test flows.

## License

This project is provided for educational purposes and does not include a formal open-source license unless otherwise stated by the repository owner.
