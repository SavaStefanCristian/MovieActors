# Movie Actors App

Android application built with Java and traditional XML layouts, demonstrating modern Android architecture (MVVM). The app allows users to view, add, edit, and delete movie actors, along with managing their profile images and viewing their associated websites.

## Architecture & Tech Stack
* **Language:** Java
* **Architecture:** MVVM (Model-View-ViewModel)
* **UI:** Traditional XML Layouts
* **Minimum SDK:** 28
* **Target SDK:** 36

## Dependencies
* **Room Database:** Used for robust, local SQLite data storage to handle all CRUD operations for the actors.
* **Lifecycle Components (ViewModel & LiveData):** Used to manage UI-related data in a lifecycle-conscious way and automatically update the UI when the database changes.
* **Glide:** Used for fast and efficient image loading, caching, and displaying images from local internal storage.
* **Material Components for Android:** Used for modern UI styling, including the App Bar, Material Cards, Floating Action Button (FAB), and Dialogs.

## How to Set Up and Run
1. **Open the Project with Android Studio**
2. **Sync Gradle:** Wait for Android Studio to index the project and download the required dependencies. If it doesn't happen automatically, sync manually
3. **Run the App:** Select your preferred target device or emulator (must be running Android API 28 or higher)