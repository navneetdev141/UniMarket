# UniMarket — College Marketplace App

<p align="center">
  <img src="screenshots/splash.png" alt="UniMarket Splash" width="220"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-brightgreen?style=for-the-badge&logo=android&logoColor=white"/>
  <img src="https://img.shields.io/badge/Language-Kotlin-purple?style=for-the-badge&logo=kotlin&logoColor=white"/>
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-blue?style=for-the-badge&logo=jetpackcompose&logoColor=white"/>
  <img src="https://img.shields.io/badge/Backend-Firebase-orange?style=for-the-badge&logo=firebase&logoColor=white"/>
  <img src="https://img.shields.io/badge/Architecture-MVVM%20%2B%20Clean-red?style=for-the-badge"/>
</p>

<p align="center">
  A peer-to-peer marketplace app built for college students to buy and sell items within their campus community.
</p>

<p align="center">
  <a href="https://github.com/navneetdev141/UniMarket/releases/tag/v1.0.0">
    <img src="https://img.shields.io/badge/Download-APK%20v1.0.0-brightgreen?style=for-the-badge&logo=android&logoColor=white"/>
  </a>
</p>

---

## 📱 Screenshots

### Authentication
<p align="center">
  <img src="screenshots/login.png" width="220" alt="Login"/>
  &nbsp;&nbsp;
  <img src="screenshots/signup.png" width="220" alt="Sign Up"/>
  &nbsp;&nbsp;
  <img src="screenshots/permission.png" width="220" alt="Notification Permission"/>
</p>
<p align="center">
  <em>Login &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Sign Up &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Push Notifications</em>
</p>

### Home & Discovery
<p align="center">
  <img src="screenshots/search.png" width="220" alt="Search Feature"/>
  &nbsp;&nbsp;
  <img src="screenshots/category.png" width="220" alt="Category Filter"/>
</p>
<p align="center">
  <em>Search Listings &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Category Filter</em>
</p>

### Listing Management
<p align="center">
  <img src="screenshots/new_listing.png" width="220" alt="New Listing"/>
  &nbsp;&nbsp;
  <img src="screenshots/edit_listing.png" width="220" alt="Edit Listing"/>
  &nbsp;&nbsp;
  <img src="screenshots/listing_detail.png" width="220" alt="Listing Detail"/>
</p>
<p align="center">
  <em>Add Listing &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Edit Listing &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Listing Detail</em>
</p>

### My Listings
<p align="center">
  <img src="screenshots/my_listings.png" width="220" alt="My Listings Active"/>
  &nbsp;&nbsp;
  <img src="screenshots/sold_mark.png" width="220" alt="Sold Listings"/>
  &nbsp;&nbsp;
  <img src="screenshots/delete_confirmation.png" width="220" alt="Delete Confirmation"/>
</p>
<p align="center">
  <em>Active Listings &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Sold Stamp Overlay &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Delete Confirmation</em>
</p>

### Wishlist & Profile
<p align="center">
  <img src="screenshots/wishlist.png" width="220" alt="Wishlist"/>
  &nbsp;&nbsp;
  <img src="screenshots/profile.png" width="220" alt="Profile"/>
</p>
<p align="center">
  <em>Wishlist &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Profile with Stats</em>
</p>

---

## 🎥 Demo

[![UniMarket Demo](https://img.youtube.com/vi/3OqzZJwMck0/maxresdefault.jpg)](https://www.youtube.com/watch?v=3OqzZJwMck0)

> Click the thumbnail above to watch the full app demo on YouTube

---

## ✨ Features

### 🔐 Authentication
- Email & password signup and login via **Firebase Auth**
- Persistent login session across app restarts
- User profile creation on signup with name, email, and phone number
- Real-time auth state listener using `callbackFlow`

### 🏠 Home & Discovery
- Real-time listings feed synced from **Firebase Firestore**
- **Search** listings by title or description
- **Filter** by category — Stationery, Sports Equipment, Home Appliances, Others
- **Sort** by Latest, Price Low to High, Price High to Low
- Shimmer skeleton loading cards for smooth first-load UX
- Own listings hidden from home feed automatically
- Live listing count shown in top bar

### 🔔 Push Notifications
- Real-time Firestore listener for new listings
- Push notification sent whenever a new listing is posted by another user
- Android 13+ notification permission request on first launch

### 📦 Listings
- Create listings with title, description, price, category, phone number and up to **5 images**
- Images uploaded to **Cloudinary** via Retrofit multipart
- Edit existing listings with pre-filled form
- Delete listings with confirmation dialog
- Mark listings as **Sold** (stamp overlay) or **Active** toggle
- Horizontal image pager with dot indicators on detail screen
- Direct **WhatsApp contact** button to reach the seller

### ❤️ Wishlist
- Add or remove listings from wishlist with a single heart tap
- Dedicated wishlist screen with live saved item count
- Wishlist state synced with Firestore and cached in Room
- Smooth exit animation when items are removed

### 👤 Profile
- Gradient header with user avatar initial
- View name, email, and phone number
- **Marketplace Stats** — Posted, Active, and Sold listing counts (live from Room)

### 🛡️ Error Handling
- Typed error system using `AppError` sealed class extending `Exception`
- `AppErrorMapper` converts raw Firebase/network exceptions to user-friendly types
- Snackbar-based non-blocking error display across all screens
- Inline real-time validation on all form fields

### ⚡ Offline Support
- **Room database** caches all listings and wishlist locally
- App loads from cache instantly — no blank screen on reopen
- Syncs with Firestore in background via `syncListings()`

### 🌙 Theme
- Full **dark and light mode** support following system setting
- Custom Blue/Indigo **Material 3** color scheme
- Consistent design system — cards, pills, badges, buttons all share the same tokens

---

## 🏗️ Architecture

This app follows **Clean Architecture** with **MVVM** pattern:

```
UniMarket/
├── data/
│   ├── local/                  # Room — DAOs, Entities, Database
│   ├── mapper/                 # DTO ↔ Entity ↔ Domain mappers
│   ├── remote/                 # Firestore + Cloudinary services, DTOs
│   └── repository/             # Repository implementations
│
├── DI/                         # Hilt modules
│   ├── DatabaseModule.kt
│   ├── FirebaseModule.kt
│   ├── NetworkModule.kt
│   └── RepositoryModule.kt
│
├── domain/                     # Business logic — pure Kotlin
│   ├── model/                  # Domain models (Listing, UserProfile, Wishlist)
│   └── repository/             # Repository interfaces
│
├── presentation/
│   ├── auth/                   # Login, Signup, AuthViewModel, AuthState
│   ├── components/             # Reusable composables (ListingItem, ShimmerCard…)
│   ├── navigation/             # NavGraph
│   ├── screens/                # All app screens
│   └── viewmodel/              # ListingViewModel, ProfileViewModel
│
└── utils/
    ├── AppError.kt             # Sealed error type system
    ├── AppErrorExtensions.kt   # toUserMessage() for Snackbar
    ├── AppErrorMapper.kt       # Exception → AppError mapping
    └── NotificationHelper.kt
```

---

## 🛠️ Tech Stack

| Category | Technology |
|----------|-----------|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM + Clean Architecture |
| DI | Hilt |
| Local DB | Room |
| Remote DB | Firebase Firestore |
| Auth | Firebase Authentication |
| Image Upload | Cloudinary (Retrofit Multipart) |
| Image Loading | Coil |
| Navigation | Jetpack Navigation Compose |
| Async | Kotlin Coroutines + StateFlow + Flow |
| Notifications | Android NotificationManager |
| Min SDK | 25 (Android 7.1) |
| Target SDK | 36 |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 21
- Android SDK 25+
- A Firebase project
- A Cloudinary account

### Setup

**1. Clone the repository**
```bash
git clone https://github.com/navneetdev141/UniMarket.git
cd UniMarket
```

**2. Firebase Setup**
- Go to [Firebase Console](https://console.firebase.google.com/) and create a project
- Add an Android app with package name `com.example.localmarketplace`
- Download `google-services.json` and place it inside the `app/` folder
- Enable **Email/Password** Authentication
- Create a **Firestore** database

**3. Cloudinary Setup**
- Create a free account at [Cloudinary](https://cloudinary.com/)
- Create an **unsigned upload preset**
- In `CloudinaryService.kt`, replace the preset:
```kotlin
val presetPart = "your_upload_preset".toRequestBody(...)
```
- In `NetworkModule.kt` or `CloudinaryApi.kt`, replace the cloud name in the base URL:
```kotlin
.baseUrl("https://api.cloudinary.com/v1_1/your_cloud_name/")
```

**4. Build and Run**

Open in Android Studio and run on a device or emulator (API 25+).

---

## 🔥 Firestore Data Structure

```
firestore/
├── listings/{listingId}
│   ├── id, title, description, price
│   ├── category, imageUrls[]
│   ├── userId, phoneNumber
│   ├── createdAt, isActive, isSold
│
└── users/{userId}
    ├── userId, name, email, phoneNumber
```

---

## 🛡️ Error Handling System

```kotlin
// 1. AppError — typed errors instead of raw strings
sealed class AppError : Exception() {
    object NoInternet : AppError()
    object InvalidCredentials : AppError()
    object UploadFailed : AppError()
    // ...
}

// 2. AppErrorMapper — converts raw exceptions
AppErrorMapper.map(exception) // → AppError.NoInternet

// 3. AppErrorExtensions — readable messages
appError.toUserMessage() // → "No internet connection. Please check your network."

// 4. Snackbar display — non-blocking, consistent across all screens
snackbarHostState.showSnackbar(error.toUserMessage())
```

---

## 📄 License

```
MIT License — feel free to use this project as a reference or learning resource.
```

---

## 👨‍💻 Author

Built with ❤️ by **Navneet Kumar**

[![GitHub](https://img.shields.io/badge/GitHub-navneetdev141-black?style=flat&logo=github)](https://github.com/navneetdev141)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue?style=flat&logo=linkedin)](https://linkedin.com/in/navneet-kumar-70b678325)

---

<p align="center">⭐ Star this repo if you found it helpful!</p>
