# TextSwipe

<p align="center">
<img width="128" height="128" alt="textswipe_iconpng" src="https://github.com/user-attachments/assets/a1b7ec78-1066-424f-a88d-040e16779ed7" />
</p>


**TextSwipe** is a personal reading app designed for discovering, browsing, and saving interesting cards such as texts, quotes, forum posts, and polls. It provides a simple and distraction-free way to explore content, bookmark your favorites, and organize your own collections of content.

## Features

### 📰 Feed
- Browse an endless feed of text cards.
- Explore different types of content, including texts, quotes, forum posts, and polls.
- Add cards to bookmarks.

### ⭐ Bookmarks
- Save interesting cards for later.
- View and manage your bookmarked cards.
- Open saved cards in detail view.

### 🔍 Search
- Search for cards by title, content, or category.
- Type keywords to see results.
- View matching results instantly as you type.

### ⚙️ Settings
- Switch between System, Light, and Dark themes.
- Choose between System, English, and Russian interface languages.

## Screenshots

<table width="100%">
  <tr>
    <td width="33%" align="center"><b>Endless Feed</b></td>
    <td width="33%" align="center"><b>Search Screen</b></td>
    <td width="33%" align="center"><b>Settings</b></td>
  </tr>
  <tr>
    <td><img src="https://github.com/user-attachments/assets/484ff4b7-992a-4fb5-aa4a-24c7ec6ab3e4" width="100%"></td>
    <td><img src="https://github.com/user-attachments/assets/09cd3a7b-aaaa-4fb1-b281-e20bf25c79b0" width="100%"></td>
    <td><img src="https://github.com/user-attachments/assets/873955aa-6578-4095-8205-33934a5d1eb1" width="100%"></td>
  </tr>
</table>

## Tech Stack

**Language & UI**

- Kotlin 2.0.21
- Jetpack Compose
- Material 3
- Material Icons Extended
- Navigation Compose

**Data & Storage**

- Room
- Preferences DataStore
- Kotlin Serialization

**Additional Libraries**

- Coil for image loading
- AndroidX AppCompat

## Architecture

The application follows the MVVM architectural pattern with a layered project structure:

- **Presentation Layer** handles UI components, screens, and UI state using Jetpack Compose and ViewModels.
- **Domain Layer** contains business logic and Use Cases that coordinate application operations.
- **Data Layer** manages data sources and repositories. ViewModels interact with repositories either through Use Cases or directly when appropriate.

**Additional architectural components**:

- Kotlin Coroutines and Flow for asynchronous operations and reactive state management.
- Hilt for dependency injection.

## Getting Started

### Prerequisites
To build and run the project, you will need:

- Android Studio: Otter 2 Feature Drop (2025.2.2 Patch 1) or compatible version.
- JDK: 17 or newer.
- Kotlin: 2.0.21.
- Android Gradle Plugin: 8.13.2.
- Gradle: 8.13.
- Minimum SDK: API 24 (Android 7.0).
- Target SDK: API 36.

The project targets JVM 11 bytecode.

The application currently works entirely offline and does not require an internet connection or external backend services.

### Build & Run

1. Clone the repository:
   ```bash
   git clone https://github.com/iso-arkisto/TextSwipe.git
   ```
2. Open the project in Android Studio.
3. Sync Gradle and let the IDE download all dependencies.
4. Run the app on an emulator or a physical device.

## Roadmap
The following features and improvements are planned for future releases. 
- [ ] Sort search results and bookmarks alphabetically
- [ ] Organize bookmarks into custom user-created folders
- [ ] Import feature with a dedicated screen for uploading custom cards
- [ ] More granular reading settings, such as font size and line spacing
- [ ] Filter search results and bookmarks by category and card type

## License

This project is licensed under the Apache License, Version 2.0 – see the LICENSE file for details.
