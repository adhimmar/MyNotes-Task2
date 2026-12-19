# MyNotes – Android Notes Taking App

A simple and user-friendly Android Notes application developed using Kotlin, Jetpack Compose, and Room Database as part of my Android App Development Internship at MainCrafts Technology.

## Features

- Create new notes.
- View all saved notes.
- Edit existing notes.
- Delete notes with confirmation.
- Persistent storage using Room Database.
- Display note creation date and time.
- Attractive pastel-colored note cards.
- Empty-state screen when no notes are available.

## Technologies Used

- Kotlin
- Jetpack Compose
- Room Database
- Kotlin Coroutines
- StateFlow
- Android Studio

## Database Architecture

The application uses Room Database with the following components:

- **NoteEntity:** Defines the note data structure.
- **NoteDao:** Handles database operations.
- **NoteDatabase:** Creates and manages the database.
- **NoteRepository:** Provides access to database operations.
- **NotesViewModel:** Manages application data and UI state.

## Database Migration

Implemented Room database migration from version 1 to version 2 to add a creation timestamp column while preserving existing notes.

## Application Screenshots

### 1. Home Screen
![Home Screen](screenshots/home-screen.png)

### 2. Empty State
![Empty State](screenshots/empty-state.png)

### 3. Add/Edit Note
![Add Edit Note](screenshots/add-edit-note.png)

### 4. Delete Confirmation
![Delete Confirmation](screenshots/delete-confirmation.png)

## Download and Installation

### Download APK

**[⬇️ Download MyNotes v1.0.0](https://github.com/adhimmar/MyNotes-Task2/releases/tag/v1.0.0)**

### Installation Steps

1. Click the download link above.
2. Download `app-debug.apk` from the Assets section.
3. Open the downloaded APK on your Android device.
4. Allow installation from this source if prompted.
5. Install and enjoy MyNotes!

**Note:** This is the first release of MyNotes.

## Future Improvements

- Search notes.
- Add categories and tags.
- Add dark mode.
- Add note reminders.

## Internship Information

**Organization:** MainCrafts Technology  
**Internship:** Android App Development  
**Project:** Task 2 – Room Database and Persistent CRUD Operations

---

Developed with ❤️ using Kotlin and Android Studio.
