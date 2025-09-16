# Investment App

An Android application that demonstrates a three-screen investment portfolio management system with API integration.

[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Material Design](https://img.shields.io/badge/Material%20Design-757575?style=for-the-badge&logo=material-design&logoColor=white)](https://material.io/)

## 📱 Screenshots

*Coming soon - Add screenshots of your app here*

## 🚀 Quick Start

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 28 or higher
- Java 11 or higher

### Installation

1. Clone the repository:
```bash
git clone https://github.com/abyeadfaisal/Investment-App.git
```

2. Open the project in Android Studio

3. Build and run the app:
```bash
./gradlew assembleDebug
```

### Login Credentials
- **Username:** `Abyead Faisal`
- **Password:** `8098828`

## Features

### 1. Login Screen
- Clean Material Design login interface
- Username and password input fields
- API authentication with error handling
- Progress indicator during login process
- Navigation to Dashboard upon successful login

### 2. Dashboard Screen
- Displays a list of investment entities in a RecyclerView
- Shows asset type, ticker, current price, and dividend yield
- Card-based layout with Material Design components
- Click navigation to detailed view
- Toolbar with app title

### 3. Details Screen
- Full details view for selected investment entity
- Displays all entity information including description
- Material Design cards for organized information display
- Back navigation support
- Responsive layout with proper spacing

## Technical Implementation

### Architecture
- **MVVM Pattern**: Uses ViewModels for data management
- **LiveData**: Reactive data binding for UI updates
- **View Binding**: Type-safe view references
- **Material Design**: Modern UI components and styling

### Key Components

#### Data Models
- `Entity`: Parcelable data class for investment entities
- `LoginRequest/LoginResponse`: API request/response models

#### Activities
- `LoginActivity`: Handles user authentication
- `DashboardActivity`: Displays investment list with RecyclerView
- `DetailsActivity`: Shows detailed entity information

#### Adapters
- `EntityAdapter`: RecyclerView adapter with ViewHolder pattern

#### ViewModels
- `DashboardViewModel`: Manages investment data and loading states

### API Integration
- Retrofit for HTTP client
- Coroutines for asynchronous operations
- Error handling for network failures
- Keypass validation for authentication

## Investment Entities

The app displays 7 different types of investment entities:

1. **Stock (AAPL)** - Apple Inc. shares
2. **Bond (VBMFX)** - Vanguard Total Bond Market Index Fund
3. **ETF (SPY)** - SPDR S&P 500 ETF Trust
4. **Cryptocurrency (BTC)** - Bitcoin
5. **Real Estate (VNQ)** - Vanguard Real Estate ETF
6. **Commodity (GLD)** - SPDR Gold Shares
7. **Mutual Fund (VFIAX)** - Vanguard 500 Index Fund

## Dependencies

- **AndroidX Core KTX**: Core Android extensions
- **Material Design Components**: UI components
- **RecyclerView**: List display
- **Retrofit**: HTTP client
- **Lifecycle Components**: ViewModels and LiveData
- **Coroutines**: Asynchronous programming

## Navigation Flow

1. **LoginActivity** → (successful login) → **DashboardActivity**
2. **DashboardActivity** → (item click) → **DetailsActivity**
3. **DetailsActivity** → (back button) → **DashboardActivity**

## Styling

- Material Design 3 components
- Custom color scheme with semantic colors
- Card-based layouts with elevation
- Responsive design for different screen sizes
- Proper spacing and typography

## 🏗️ Project Structure

```
app/
├── src/main/java/com/example/myassssmentapplication/
│   ├── LoginActivity.kt              # Login screen with API integration
│   ├── DashboardActivity.kt          # Main dashboard with RecyclerView
│   ├── DetailsActivity.kt            # Detailed view of investment entities
│   ├── model/
│   │   └── Entity.kt                 # Data model for investment entities
│   ├── ui/
│   │   └── EntityAdapter.kt          # RecyclerView adapter
│   ├── viewmodel/
│   │   └── DashboardViewModel.kt     # MVVM ViewModel
│   └── ApiService.kt                 # Retrofit API service
├── src/main/res/
│   ├── layout/                       # XML layouts
│   ├── values/                       # Colors, strings, themes
│   └── drawable/                     # Icons and graphics
└── build.gradle.kts                  # App-level build configuration
```

## 🛠️ Technologies Used

- **Language:** Kotlin
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI Framework:** Android Views with Material Design
- **Networking:** Retrofit 2
- **Async Operations:** Kotlin Coroutines
- **Data Binding:** View Binding
- **Dependency Injection:** Manual (can be upgraded to Hilt)
- **Build System:** Gradle with Kotlin DSL

## 📋 API Integration

The app integrates with a REST API for authentication:
- **Endpoint:** `POST /sydney/auth`
- **Request:** `LoginRequest(username, password)`
- **Response:** `LoginResponse(keypass)`
- **Validation:** Requires keypass = "Investment" for access

## 🎨 Design System

- **Material Design 3** components throughout
- **Custom color scheme** with semantic colors
- **Card-based layouts** with elevation
- **Responsive design** for different screen sizes
- **Proper spacing and typography**

## 🧪 Testing

- Unit tests included in `src/test/`
- Instrumented tests in `src/androidTest/`
- Run tests with: `./gradlew test`

## 📦 Build Variants

- **Debug:** Development build with debugging enabled
- **Release:** Production build (configure signing for distribution)

## 🚀 Deployment

1. **Debug APK:** `./gradlew assembleDebug`
2. **Release APK:** `./gradlew assembleRelease` (requires signing configuration)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -m "Add feature"`
4. Push to branch: `git push origin feature-name`
5. Submit a pull request

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👨‍💻 Author

**Abyead Faisal**
- GitHub: [@abyeadfaisal](https://github.com/abyeadfaisal)

## 🙏 Acknowledgments

- Material Design guidelines
- Android development best practices
- Kotlin coroutines documentation
- Retrofit library

---

⭐ **Star this repository if you found it helpful!**

