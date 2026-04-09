# SIT708 Task 4.1P – Personal Event Planner App

**Student:** Bisheshwar Das  
**Student ID:** S225010182  
**Unit:** SIT708 – Mobile Application Development  
**University:** Deakin University  

---

## Overview

A Personal Event Planner Android app that allows users to create, view, edit, and delete upcoming events. All data is stored locally on the device using the Room Persistence Library.

---

## Features

- **Add Events** – Title, Category, Location, Date & Time
- **Event List** – All upcoming events sorted by date automatically
- **Edit Events** – Tap the edit icon to modify any event
- **Delete Events** – Remove events with Snackbar confirmation
- **Input Validation** – Title and Date/Time are required; past dates are blocked
- **Empty State** – Friendly message when no events exist
- **Bottom Navigation** – Switch between Events and Add Event screens

---

## Tech Stack

| Component | Technology |
|---|---|
| Language | Java |
| Database | Room Persistence Library |
| Architecture | ViewModel + LiveData + Repository |
| Navigation | Jetpack Navigation Component |
| UI | Fragments + BottomNavigationView + MaterialCardView |
| Min SDK | API 24 (Android 7.0) |

---

## Project Structure

```
com.example.eventplanner/
├── Event.java
├── EventDao.java
├── EventDatabase.java
├── EventRepository.java
├── EventViewModel.java
├── EventAdapter.java
├── MainActivity.java
├── EventListFragment.java
└── AddEditEventFragment.java
```

---

## How to Run

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle
4. Run on emulator or physical device (API 24+)

---

## AI Declaration

Claude by Anthropic was used as a supplementary tool to assist with concepts, debugging, and documentation.
