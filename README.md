# Namma-HomeStay

**A Rural Home-Stay Host Portal Application**

Namma-HomeStay is an Android application built for rural homestay hosts to manage their property, update daily menus, respond to traveler inquiries, and promote nearby attractions — all from a single, easy-to-use mobile app.

> *"Namma" means "Our" in Kannada — reflecting the community spirit of rural hospitality.*

---

## Student Details

| Field | Details |
|-------|---------|
| **Name** | UDAYAKUMAR SAVALKAR |
| **USN** | 1ME22CS165 |
| **College** | MS Engineering College |
| **Academic Year** | 2025-2026 |
| **Domain** | Hospitality / Rural Tourism |
| **Platform** | Android (Java) |

---

## Features

### 1. Splash Screen
- Branded launch screen with Namma-HomeStay logo
- Deep forest green theme with house icon
- Auto-navigates to Home Screen after 1.5 seconds

### 2. Home Dashboard
- Welcome card with gradient green background
- 2x2 navigation grid with color-coded cards
- One-tap access to all features

### 3. My Home Profile
- Upload photos: Room, Toilet, Farm/Surroundings
- Gallery-based image picker with Firebase Storage upload
- Verification Checklist: Cleanliness, Water, WiFi checkboxes
- All data persisted to Firebase Firestore

### 4. Daily Menu
- Update dinner specials in under 60 seconds
- Real-time Firestore sync with snapshot listeners
- Timestamp tracking for last update

### 5. Inquiry Box
- View traveler messages in card-based list
- One-tap "Call" button opens phone dialer
- Real-time updates via Firestore listeners

### 6. Local Guide
- Curated list of 8 nearby "Secret Spots"
- Waterfalls, viewpoints, temples, sacred groves
- Works fully offline

---

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Java |
| IDE | Android Studio |
| Database | Firebase Firestore |
| Storage | Firebase Storage |
| UI Framework | Material Design 3 |
| Image Loading | Glide 4.16 |
| Lists | RecyclerView + CardView |
| Min SDK | API 24 (Android 7.0) |
| Target SDK | API 34 (Android 14) |

---

## Project Structure

```
app/src/main/java/com/nammahomestay/
├── ui/
│   ├── splash/        SplashActivity.java
│   ├── home/          MainActivity.java
│   ├── profile/       HomeProfileActivity.java
│   ├── menu/          DailyMenuActivity.java
│   ├── inquiry/       InquiryBoxActivity.java
│   └── guide/         LocalGuideActivity.java
├── model/
│   ├── Inquiry.java
│   └── SecretSpot.java
└── adapter/
    ├── InquiryAdapter.java
    └── SecretSpotAdapter.java
```

---

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/Namma-HomeStay.git
   ```

2. **Open in Android Studio**
   - File → Open → Select the `Namma-HomeStay` folder
   - Let Gradle sync complete

3. **Configure Firebase**
   - Go to [Firebase Console](https://console.firebase.google.com)
   - Create a new project named `NammaHomeStay`
   - Add an Android app with package name: `com.nammahomestay`
   - Download `google-services.json` and place it in the `app/` folder
   - Enable **Firestore Database** (Start in test mode)
   - Enable **Storage** (Start in test mode)

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click the Run button in Android Studio

---

## APK Download

You can download the latest APK from the [Releases](https://github.com/YOUR_USERNAME/Namma-HomeStay/releases) section.

---

## Permissions

| Permission | Purpose |
|------------|---------|
| `INTERNET` | Firebase communication |
| `READ_EXTERNAL_STORAGE` | Gallery photo selection |
| `READ_MEDIA_IMAGES` | Gallery access (Android 13+) |
| `CALL_PHONE` | Dial traveler phone numbers |

---

## Color Palette

The UI uses warm, earthy tones to reflect rural hospitality:

| Color | Hex | Usage |
|-------|-----|-------|
| Forest Green | `#2E7D32` | Primary / Toolbar |
| Dark Green | `#1B5E20` | Status bar / Splash |
| Warm Brown | `#795548` | Secondary accents |
| Burnt Orange | `#E65100` | Tertiary / Menu theme |
| Cream | `#FFF8E1` | Background |

---

## Firestore Database Structure

```
homestays/
└── my_homestay/
    ├── cleanliness: boolean
    ├── water: boolean
    ├── wifi: boolean
    ├── room_photo: string (URL)
    ├── toilet_photo: string (URL)
    ├── farm_photo: string (URL)
    ├── daily_menu/
    │   └── today/
    │       ├── specials: string
    │       ├── updatedAt: string
    │       └── updatedAtMillis: number
    └── inquiries/
        └── {auto-id}/
            ├── travelerName: string
            ├── message: string
            ├── phone: string
            └── timestamp: string
```

---

## License

This project is developed for academic purposes at MS Engineering College (2025-2026).

---

**Developed by UDAYAKUMAR SAVALKAR | USN: 1ME22CS165 | MS Engineering College**
