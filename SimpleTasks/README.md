# SimpleTasks

SimpleTasks is a minimalist Android application designed to help users manage their daily tasks efficiently. Built with modern Android development practices, it leverages Room Persistence Library for local data storage, ViewModel and LiveData for robust UI data handling, Dagger Hilt for dependency injection, and Android Navigation Component for seamless screen transitions. The app also features a basic light/dark theme for enhanced user experience.

## Features

- **Task Management**: Add, edit, and delete tasks.
- **Swipe-to-Delete**: Easily remove tasks with a swipe gesture.
- **Persistence**: Tasks are stored locally using Room, ensuring data is saved across app sessions.
- **Clean Architecture**: Utilizes ViewModel and LiveData for a clear separation of concerns.
- **Dependency Injection**: Implemented with Dagger Hilt for manageable and testable code.
- **Navigation**: Smooth navigation between the task list and add/edit task screens.
- **Theming**: Supports both light and dark themes.

## Technologies Used

- **Kotlin**: Primary development language.
- **Android Jetpack Components**:
    - **Room**: For local database persistence.
    - **ViewModel & LiveData**: For UI-related data handling and lifecycle awareness.
    - **Navigation Component**: For managing app navigation.
    - **Material Components**: For modern UI elements and theming.
- **Dagger Hilt**: For dependency injection.
- **Coroutines**: For asynchronous operations and background processing.
- **Mockito & JUnit**: For unit testing.
- **Espresso**: For UI testing.

## Setup and Installation

To get a local copy up and running, follow these simple steps.

### Prerequisites

- Android Studio Arctic Fox (2021.3.1) or newer.
- Android SDK (API Level 21 or higher).

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/SimpleTasks.git
   ```
2. **Open the project in Android Studio:**
   - In Android Studio, select `File > Open` and navigate to the cloned `SimpleTasks` directory.
3. **Sync Gradle:**
   - Android Studio will automatically sync the project with Gradle files. If not, click `File > Sync Project with Gradle Files`.
4. **Run the application:**
   - Connect an Android device or start an emulator.
   - Click the `Run` button (green triangle) in the toolbar to install and launch the app.

## Project Structure

```
SimpleTasks/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/simpletas/
│   │   │   │   ├── data/             # Room entities, DAOs, and Repository
│   │   │   │   ├── di/               # Dagger Hilt modules
│   │   │   │   ├── view/             # Activities and Fragments
│   │   │   │   └── viewmodel/        # ViewModels
│   │   │   └── res/              # Android resources (layouts, drawables, values)
│   │   ├── androidTest/          # Espresso UI tests
│   │   └── test/                 # Unit tests
├── build.gradle              # Top-level Gradle build file
└── settings.gradle             # Gradle settings file
```

## Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

Distributed under the MIT License. See `LICENSE` for more information.

## Contact

Your Name - [your_email@example.com](mailto:your_email@example.com)

Project Link: [https://github.com/your-username/SimpleTasks](https://github.com/your-username/SimpleTasks)