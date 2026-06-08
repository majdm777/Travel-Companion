# Comprehensive Travel Companion App

An all-in-one Android travel companion that helps users plan, organize, and manage their trips, including trip planning, packing lists, and a travel journal with photos.

## Features

### Home Page
- Displays upcoming trips with countdown timers
- Uses RecyclerView with CardView for trip cards
- Pull-to-refresh with SwipeRefreshLayout
- Budget progress tracking

### Trip Details Page
- View and edit trip details (destination, dates, budget, notes)
- Bottom Navigation for sub-pages (Overview, Packing, Journal)
- Open destination in Google Maps
- Budget breakdown display

### Packing List Page
- Create and manage packing items per trip
- Category-based organization (Clothing, Toiletries, Electronics, Documents)
- Progress tracking with visual indicator
- Swipe-to-delete functionality

### Travel Journal Page
- Add journal entries with text and photos
- Camera integration for taking photos
- Gallery picker for existing photos
- Full-screen image viewer

## Concepts Demonstrated

### UI Components
- **Navigation Drawer** - Main app navigation
- **Bottom Navigation** - Trip details sub-pages
- **Toolbar/App Bar** - With navigation icon
- **RecyclerView** - Efficient list display
- **CardView** - Material Design cards
- **FloatingActionButton** - Primary actions

### Input Controls
- **EditText/TextInputLayout** - Text input with validation
- **DatePicker** - Date selection dialogs
- **Spinner** - Dropdown selection
- **RadioButtons** - Single choice selection
- **CheckBoxes** - Multiple choice selection

### Data Persistence
- **Room Database** - SQLite abstraction layer
  - Entities: Trip, PackingItem, JournalEntry
  - DAOs with LiveData queries
  - Foreign key relationships
- **SharedPreferences** - User settings storage

### Dialogs
- **AlertDialog** - Confirmations and warnings
- **BottomSheetDialog** - Add item forms
- **DatePickerDialog** - Date selection

### Intents & Navigation
- **Explicit Intents** - Activity navigation
- **Implicit Intents** - Open Google Maps, Camera
- **FileProvider** - Secure file sharing

### Permissions
- **Runtime Permissions** - Camera and storage
- **Permission handling** - Request and check

### Lifecycle
- **Activity Lifecycle** - State management
- **Fragment Lifecycle** - View creation
- **State Restoration** - Configuration changes

## Project Structure

```
app/
├── src/main/
│   ├── java/com/travelcompanion/
│   │   ├── MainActivity.java
│   │   ├── TripDetailsActivity.java
│   │   ├── PackingListActivity.java
│   │   ├── TravelJournalActivity.java
│   │   ├── AddEditTripActivity.java
│   │   ├── AddJournalEntryActivity.java
│   │   ├── FullScreenImageActivity.java
│   │   ├── SettingsActivity.java
│   │   ├── TravelCompanionApp.java
│   │   ├── adapters/
│   │   │   ├── TripAdapter.java
│   │   │   ├── PackingItemAdapter.java
│   │   │   └── JournalEntryAdapter.java
│   │   ├── database/
│   │   │   ├── AppDatabase.java
│   │   │   ├── dao/
│   │   │   │   ├── TripDao.java
│   │   │   │   ├── PackingItemDao.java
│   │   │   │   └── JournalEntryDao.java
│   │   │   └── entities/
│   │   │       ├── Trip.java
│   │   │       ├── PackingItem.java
│   │   │       └── JournalEntry.java
│   │   ├── fragments/
│   │   │   ├── HomeFragment.java
│   │   │   ├── TripsFragment.java
│   │   │   ├── SettingsFragment.java
│   │   │   └── AboutFragment.java
│   │   └── utils/
│   │       ├── PreferencesManager.java
│   │       ├── PermissionHelper.java
│   │       └── DateUtils.java
│   ├── res/
│   │   ├── layout/
│   │   ├── menu/
│   │   ├── values/
│   │   ├── drawable/
│   │   └── xml/
│   └── AndroidManifest.xml
├── build.gradle
└── proguard-rules.pro
```

## Dependencies

- AndroidX AppCompat
- Material Components
- Room Persistence Library
- Navigation Components
- RecyclerView & CardView
- SwipeRefreshLayout
- Glide (Image Loading)
- Volley (Network Requests)

## Getting Started

1. Open the project in Android Studio
2. Sync Gradle files
3. Run on emulator or device (API 24+)

## Requirements

- Android Studio Arctic Fox or later
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Java 8

## Sample Data

The app includes sample trips that are created on first launch:
- Paris, France (Upcoming)
- Tokyo, Japan (Upcoming)
- New York, USA (Completed with journal entries)

## License

This project is for educational purposes.
