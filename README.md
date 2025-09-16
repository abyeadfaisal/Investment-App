# My Assessment Application

An Android application that demonstrates a three-screen investment portfolio management system with API integration.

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

## Best Practices Implemented

- View Binding for type-safe view access
- MVVM architecture with ViewModels
- LiveData for reactive UI updates
- Proper error handling and user feedback
- Material Design guidelines compliance
- Clean separation of concerns
- Parcelable data classes for intent extras

