# 🌿 Karunada-Vanya — Complete Setup Guide
## ಕರುನಾಡ ವನ್ಯ · Wildlife Pride of Karnataka

---

## ✅ STEP 1 — Install Android Studio

Download from: https://developer.android.com/studio
- Install with default settings
- Open Android Studio → SDK Manager → Install **API 34**

---

## ✅ STEP 2 — Open the Project

1. Extract the ZIP file
2. Open Android Studio
3. Click **"Open"** → select the `KarunadaVanya` folder
4. Wait for Gradle sync to finish (2–5 minutes first time)

---

## ✅ STEP 3 — Set Up Firebase (REQUIRED for Alerts)

### A. Create Firebase Project
1. Go to **https://console.firebase.google.com**
2. Click **"Add project"**
3. Name it: `KarunadaVanya`
4. Disable Google Analytics (optional) → Create Project

### B. Add Android App
1. Click the **Android icon** (</> button)
2. Package name: `com.karunada.vanya`
3. App nickname: `Karunada Vanya`
4. Click **Register App**

### C. Download google-services.json
1. Click **"Download google-services.json"**
2. **REPLACE** the file at:
   ```
   KarunadaVanya/app/google-services.json
   ```
   with your downloaded file

### D. Enable Realtime Database
1. In Firebase Console → Left sidebar → **Realtime Database**
2. Click **"Create Database"**
3. Choose location: **Asia South 1 (Mumbai)**
4. Start in **Test Mode** (for demo)
5. Click **"Enable"**

### E. Set Database Rules
1. In Realtime Database → **Rules** tab
2. Paste this:
```json
{
  "rules": {
    "alerts": {
      ".read": true,
      ".write": true
    }
  }
}
```
3. Click **Publish**

---

## ✅ STEP 4 — Run the App

### Option A: Android Emulator
1. In Android Studio → **Device Manager** (top right)
2. Click **"Create Device"**
3. Choose **Pixel 6** → Next
4. Download **API 34** system image → Next → Finish
5. Press ▶ **Run** button

### Option B: Real Android Phone
1. On your phone: **Settings → About Phone → tap "Build Number" 7 times**
2. Go to **Settings → Developer Options → Enable USB Debugging**
3. Connect phone via USB
4. Select your phone in Android Studio's device dropdown
5. Press ▶ **Run**

---

## ✅ STEP 5 — Test Firebase Connection

1. Open the app → tap **Alerts tab**
2. Tap **"📍 Report Sighting"**
3. Select **Elephant** → Enter location → Submit
4. Go back to Alerts tab → your alert appears in real-time!
5. Open **Firebase Console → Realtime Database** → you'll see the data live!

---

## 📁 Project Structure

```
KarunadaVanya/
├── app/
│   ├── google-services.json        ← REPLACE WITH YOURS
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/karunada/vanya/
│       │   ├── KarunadaApp.java       (Firebase init)
│       │   ├── SplashActivity.java
│       │   ├── MainActivity.java      (Bottom nav)
│       │   ├── AlertReportActivity.java ← WRITES TO FIREBASE
│       │   ├── AnimalDetailActivity.java
│       │   ├── fragments/
│       │   │   ├── HomeFragment.java   ← READS Firebase alert
│       │   │   ├── AlertsFragment.java ← REAL-TIME Firebase listener
│       │   │   ├── WikiFragment.java   ← OFFLINE data
│       │   │   ├── SoundsFragment.java ← MediaPlayer
│       │   │   └── GuideFragment.java  ← Safety tips
│       │   ├── models/
│       │   │   ├── WildlifeAlert.java  ← Firebase model (6h expiry)
│       │   │   ├── WildlifeAnimal.java ← Wiki model
│       │   │   └── ForestSound.java
│       │   ├── adapters/
│       │   │   ├── AlertAdapter.java
│       │   │   ├── WikiAdapter.java
│       │   │   └── SoundAdapter.java
│       │   └── utils/
│       │       ├── FirebaseManager.java ← ALL Firebase operations
│       │       └── WildlifeDataHelper.java ← 8 species offline
│       └── res/
│           ├── layout/   (all XML screens)
│           ├── drawable/ (badge styles)
│           ├── values/   (colors, strings, themes)
│           ├── raw/      (add .mp3 files here for sounds)
│           └── menu/     (bottom nav)
├── build.gradle            (Firebase BOM, dependencies)
└── firebase-database-rules.json
```

---

## 🔥 Firebase Data Structure (What gets stored)

```
Realtime Database/
└── alerts/
    └── -ABC123xyz/           ← auto-generated push key
        ├── alertId: "-ABC123xyz"
        ├── animalType: "ELEPHANT"
        ├── animalEmoji: "🐘"
        ├── location: "HD Kote Road, km 14"
        ├── description: "Herd of 6 elephants"
        ├── reportedBy: "Community Member"
        ├── timestamp: 1718000000000
        ├── expiresAt: 1718021600000   ← timestamp + 6 hours
        ├── isActive: true
        └── verifiedCount: 1
```

---

## 🎵 Adding Real Forest Sounds

1. Download `.mp3` files of Karnataka wildlife sounds
2. Place them in: `app/src/main/res/raw/`
3. Name them: `tiger_roar.mp3`, `elephant_rumble.mp3`, etc.
4. Update `SoundsFragment.java` resource IDs: `R.raw.tiger_roar`

---

## 🛑 Common Errors & Fixes

| Error | Fix |
|-------|-----|
| `google-services.json not found` | Download from Firebase Console and place in `app/` folder |
| `Firebase: Permission denied` | Set database rules to test mode (see Step 3E) |
| `Gradle sync failed` | File → Invalidate Caches → Restart |
| `Cannot resolve symbol R` | Build → Clean Project → Rebuild |
| `Emulator slow` | Enable Hardware Acceleration in BIOS / use real phone |

---

## 📞 Demo Talking Points

- **Wiki tab**: "Fully offline — works without internet. 8 Karnataka species pre-loaded."
- **Alerts tab**: "Real-time Firebase connection. Data auto-expires in exactly 6 hours."
- **Report a sighting**: "Tap Submit → see it appear in Firebase Console live!"
- **Guide tab**: "Expandable safety cards — tap elephant or leopard scenario."
- **Sounds tab**: "MediaPlayer integration — drop .mp3 files in res/raw/ to activate."

---

*Built for Karnataka Forest Dept. · Karunada-Vanya v1.0*
