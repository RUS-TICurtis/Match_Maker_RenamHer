# Changelog

## 2026-10-25 - Added Camera & Image Picker Feature

### Added
- Installed `expo-image-picker` compatible with Expo SDK 58.
- Configured camera and photo library permissions in `app.json` config plugin.
- Added interactive Camera capture (`ImagePicker.launchCameraAsync`) and Photo Gallery picker (`ImagePicker.launchImageLibraryAsync`) with square aspect cropping (1:1) in `src/app/wardrobe.tsx`.
- Added item creation modal enabling users to preview photos taken or selected, set piece name, select clothing category (`hair`, `top`, `bottom`, `shoes`), color label, and tags before adding directly to their closet.

## 2026-10-25 - Micro UI/UX & Controls Upgrade

### Added
- Installed `expo-haptics` and wired tactile haptic feedback across slot machine reel snaps, lock toggles, shuffle spins, favorite toggles, and wear logs.
- Added reel position count indicators (`1/5`, `2/8`) in [SlotMachineTier.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/components/SlotMachineTier.tsx) floating info pills.
- Added styled chevron touch controls (`chevron-back`, `chevron-forward`) with glass-morphic pills and press scaling on every tier reel.
- Added hamburger menu button and bottom sheet context menu in [index.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/index.tsx) with quick actions: Lock/Unlock All Tiers, Daily Color Filter, Reset to Starting Pieces, and Full Look Inspection.
- Added press-scale micro-physics (`transform: [{ scale: pressed ? 0.95 : 1.0 }]`) across all buttons, pills, and touch targets.
- Added empty search state with clear/reset button in the Closet screen.
- Adjusted bottom navigation bar in [_layout.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/_layout.tsx) with dynamic `useSafeAreaInsets().bottom` padding and height (`56 + bottomInset`) to prevent overlap with Android 3-button/gesture navigation bars and iOS home indicators.
- Synchronized canvas viewport heights in [index.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/index.tsx) with the adjusted bottom tab bar.

## 2026-10-25 - Local Storage, Full-Screen Preview, Item Removal & In-App Settings

### Added
- Installed `@react-native-async-storage/async-storage` for local persistence.
- Created [src/services/storage.ts](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/services/storage.ts) with full CRUD operations for:
  - Wardrobe items (`loadWardrobeItems`, `saveWardrobeItems`, `addWardrobeItem`, `removeWardrobeItem`, `updateWardrobeItem`)
  - Saved lookbook outfits (`loadSavedOutfits`, `saveSavedOutfits`, `addSavedOutfit`, `removeSavedOutfit`)
  - App settings (`loadSettings`, `saveSettings`, `clearAllData`)
- Added comprehensive **In-App Settings Screen** at [src/app/settings.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/settings.tsx) and registered in [_layout.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/_layout.tsx) bottom navigation tab bar and hamburger quick menu:
  - Day-of-week color banner toggle
  - Auto-shuffle upon app open toggle
  - Global tactile haptics toggle
  - Wardrobe grid column selection (2 vs 3 columns)
  - Image compression quality selector (50%, 70%, 85%, 100%)
  - Category tags badge toggle
  - AI background removal toggle & API key input
  - Delete item confirmation dialog toggle
  - Danger Zone: Reset settings to default or wipe all saved items & lookbooks.
- Added **Full-Screen Item Preview & Zoom** in [src/app/wardrobe.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/wardrobe.tsx):
  - Tap any piece card to open full-screen high-res preview modal
  - Shows color badge, category pill, style tags, and instant favorite/unfavorite toggle
  - Dedicated "Remove from Closet" button with optional confirmation alert.
- Added **Long-Press Context Menu & Deletion**:
  - iOS ActionSheet / Android custom modal on long-press to view full screen, favorite, or delete.
- Wired [src/app/index.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/index.tsx) and [src/app/outfits.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/outfits.tsx) to persist and sync outfits and wardrobe pieces directly via local storage.

## 2026-10-25 - Style Planner, Calendar, DateTime Pickers, Events & Accessories

### Added
- Added `accessory` category to wardrobe system with curated starter items (chronograph watches, sunglasses, leather bags, chains) in [mock-data.ts](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/constants/mock-data.ts).
- Integrated `accessory` category filter pill and creation option in [wardrobe.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/wardrobe.tsx).
- Created `PlannedOutfit` schema in [wardrobe.ts](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/types/wardrobe.ts) and AsyncStorage CRUD functions (`loadPlannedOutfits`, `savePlannedOutfits`, `addPlannedOutfit`, `updatePlannedOutfit`, `removePlannedOutfit`) in [storage.ts](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/services/storage.ts).
- Built full-featured **Style Planner Screen** ([planner.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/planner.tsx)) and registered in navigation tabs ([_layout.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/_layout.tsx)):
  - **Weekly 7-Day View**: Smooth week-by-week pagination with today's indicator, event dots, and date selector.
  - **Monthly Calendar Grid**: Full month matrix with previous/next month navigation and event dots.
  - **Daily Focus & Day Color Rule**: Automatically displays the selected day's color recommendation and psychological meaning.
  - **Event & DateTime Picker Modal**:
    - Occasion/Event title input (e.g. Work presentation, Dinner date, Casual brunch).
    - Event time picker with quick presets (07:00 AM, 08:30 AM, 12:30 PM, 07:00 PM, etc.).
    - Location and notes fields.
    - Two outfit selection modes: pick from existing saved Lookbook outfits or compose directly from closet pieces with an interactive **Accessories selector**.
  - **Scheduled Occasions List**: Displays scheduled events with time/location chips, outfit slices, accessories gallery, completion checkboxes, and delete controls.
- Added Style Planner shortcut directly inside the Match Maker hamburger menu in [index.tsx](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/src/app/index.tsx).

## 2026-10-25 - Architectural Roadmap & TODO Documentation

### Documented
- Created [docs/TODO.md](file:///c:/Users/Curtis/Documents/_Github/Match_Maker_RenamHer/docs/TODO.md) detailing the upcoming feature: **Puzzle-Style Match Screen Expansion (6-Slot Carousel with Accessories)**.
  - Documented transition from 4 tiers (Hair, Tops, Bottoms, Shoes) to 6 slots (adding 2 accessory slots: Eyewear/Jewelry and Bags/Belts/Watches).
  - Documented puzzle-style interaction model: arrow keys, snap scroll reels, interlocking visual alignment, and tactile lock mechanics.




## 2026-12-28 — KMP Migration Scaffold (Phases 1–5 Starter)
- **Added**: `kmp/` Kotlin Multiplatform project alongside the existing Expo/React Native app (Expo app remains intact).
- **Gradle & Version Catalog**: `kmp/settings.gradle.kts`, `kmp/build.gradle.kts`, `kmp/gradle.properties`, `kmp/gradle/libs.versions.toml`, `kmp/shared/build.gradle.kts`, `kmp/composeApp/build.gradle.kts`.
- **Shared Domain (`commonMain`)**: Ported `WardrobeModels.kt` (from `src/types/wardrobe.ts`), `DayColorRules.kt` (from `src/constants/day-rules.ts`), and `SeedWardrobeData.kt` (from `src/constants/mock-data.ts`).
- **Shared Data (`commonMain` + platform builders)**: Implemented Room KMP `MatchMakerDatabase.kt` (`wardrobe_items`, `saved_outfits`, `planned_outfits`, `app_settings`), `MatchMakerRepository.kt`, and `DatabaseBuilder.android.kt` / `DatabaseBuilder.ios.kt`.
- **Platform Stubs**: Added `expect/actual` `BackgroundRemover` (`commonMain`, `androidMain`, `iosMain`) for future ML Kit / Vision cutout integration.
- **Shared ViewModels**: Added `HomeViewModel` and `FeatureViewModels` (`WardrobeViewModel`, `OutfitsViewModel`, `PlannerViewModel`, `RulesViewModel`, `SettingsViewModel`) exposing `StateFlow`.
- **UI Shells**: Added Android Jetpack Compose `MatchMakerTheme.kt`, `MainActivity.kt`, `AppNavHost.kt` (all 6 screens wired), and iOS SwiftUI `ContentView.swift`.

## 2026-12-28 — KMP CLI Wrapper, Modular Components & Unit Tests
- **Gradle Wrapper**: Copied `gradlew`, `gradlew.bat`, and `gradle/wrapper/` from `android/` into `kmp/` so CLI tasks can run once `JAVA_HOME` / `ANDROID_HOME` are pointed to a Gradle-compatible JDK (note: JDK 26 is currently on PATH; Gradle 8.x/AGP 8.7 requires JDK 17 or 21).
- **Shared ViewModel (`HomeViewModel.kt`)**: Added `lockedCategories` (per-tier lock/unlock respected by `selectIndex` and `shuffleAll`) and `filterByDayPalette` filtering.
- **Compose Components**: Ported `DayThemeBanner.kt` and `SlotMachineTier.kt` (`HorizontalPager`, haptics, floating info pill, lock button, prev/next chevrons).
- **Compose Screens**: Extracted `HomeScreen.kt` to `ui/screens/` and wired it in `AppNavHost.kt`.
- **Unit Tests**: Added `DayColorRulesTest.kt` in `kmp/shared/src/commonTest/`.

## 2026-12-28 — Modularized Remaining KMP Compose Screens
- **Added**: `WardrobeScreen.kt` (category filter chips, grid cards, favorite & delete actions), `OutfitsScreen.kt` (empty state, day tag chip, delete), `PlannerScreen.kt` (completion toggle, event metadata, delete), `RulesScreen.kt` (today highlight, full color swatches), and `SettingsScreen.kt` (grid column selector, toggles, reset confirmation dialog).
- **Updated**: Slimmed `AppNavHost.kt` to navigation-only wiring for all 6 modular screens.

## 2026-12-28 — Verified KMP `:shared:testDebugUnitTest` Build & Tests
- **Gradle wrapper**: Switched `kmp/gradle/wrapper/gradle-wrapper.properties` from `gradle-9.4.1-bin.zip` to cached `gradle-8.13-bin.zip` (matches AGP 8.7.3 + Kotlin 2.1.0).
- **Verified**: `.\gradlew.bat :shared:testDebugUnitTest --no-daemon` passed (`BUILD SUCCESSFUL`, 17 actionable tasks) using JDK 21 (`C:\Program Files\Java\jdk-21.0.10`) and `ANDROID_HOME=C:\Users\Curtis\AppData\Local\Android\Sdk`. Room KMP schema exported via `copyRoomSchemas`.

## 2026-12-28 — Verified KMP `:composeApp:compileDebugKotlin`
- **Fixed**: Added `createDatabase(...)` helper in `DatabaseBuilder.android.kt` and `DatabaseBuilder.ios.kt` and updated `MainActivity.kt` so `:composeApp` does not require `androidx.room.RoomDatabase.Builder` on its compile classpath.
- **Verified**: `.\gradlew.bat :composeApp:compileDebugKotlin --no-daemon` passed (`BUILD SUCCESSFUL` in 39s, 27 tasks) with zero errors and zero warnings.

## 2026-12-28 — KMP Feature Parity Complete (Ready to Promote to Root)
- **Build Script**: Added `kmp/build_android.ps1` mirroring `Stat_resharer/build_android.ps1` (JDK 21 preference, `ANDROID_HOME` detection, target/ABI selection, optional unit tests, iteration-numbered export to `_iterative_development`, keystore helper, and optional `adb install`).
- **Wardrobe Add-Item Sheet**: Added `AddWardrobeItemSheet.kt` with Android native `PickVisualMedia` image picker, name, category chips, color presets, and tags; wired via FAB in `WardrobeScreen.kt`.
- **Planner Event Creator**: Added `AddPlannerEventDialog.kt` (event title, date, time, location, notes); wired via FAB in `PlannerScreen.kt`.
- **Background Removal (Android)**: Implemented `BackgroundRemover.android.kt` with `BitmapFactory` downsampling to max 1080px, Remove.bg multipart upload via `HttpURLConnection`, and local PNG fallback in `wardrobe_cutouts/`.
- **Verified**: Both `:shared:testDebugUnitTest` and `:composeApp:compileDebugKotlin` passed (`BUILD SUCCESSFUL`, zero errors, zero warnings in `:composeApp`).

## 2026-12-28 — Promoted KMP to Root & Purged React Native / Expo
- **Removed**: `src/`, `android/`, `node_modules/`, `.expo/`, `app.json`, `eas.json`, `package.json`, `package-lock.json`, `tsconfig.json`, `eslint.config.js`, `expo-env.d.ts`.
- **Promoted**: Moved all KMP project files from `kmp/` to the repository root (`settings.gradle.kts`, `build.gradle.kts`, `gradle/`, `gradlew`, `gradlew.bat`, `build_android.ps1`, `shared/`, `composeApp/`, `iosApp/`).
- **Updated**: `.gitignore` replaced with KMP/Gradle/Android/iOS ignore rules.

## 2026-12-28 — Lifecycle-Scoped ViewModels in `AppNavHost.kt`
- **Updated**: Replaced `remember { ... }` with `viewModel { ... }` (`androidx.lifecycle.viewmodel.compose.viewModel`) in `composeApp/src/main/kotlin/com/matchmaker/app/ui/AppNavHost.kt` so all 6 ViewModels (`HomeViewModel`, `WardrobeViewModel`, `OutfitsViewModel`, `PlannerViewModel`, `RulesViewModel`, `SettingsViewModel`) are retained across configuration changes / activity recreation.

## 2026-12-28 — APK Size Optimization (18.41 MB → 3.22 MB) & Preset Controls
- **Replaced `material-icons-extended`**: Added inline `AppIcons.kt` (~125 lines) and updated `AppNavHost.kt`, `AddWardrobeItemSheet.kt`, `DayThemeBanner.kt`, `SlotMachineTier.kt`, and `PlannerScreen.kt`. Removed `compose-material-icons-extended` from `gradle/libs.versions.toml` and `composeApp/build.gradle.kts`.
- **Enabled R8 & ABI Filtering**: Configured `isMinifyEnabled = true`, `isShrinkResources = true`, `composeApp/proguard-rules.pro`, and `-PtargetAbi` → `ndk.abiFilters` in `composeApp/build.gradle.kts`.
- **Preset Controls**: Added `presetsCleared` to `AppSettings` (`WardrobeModels.kt`), updated `MatchMakerRepository.kt` (`seedIfEmpty()`, `clearWardrobeItems()`, `loadStarterPresets()`, `clearAllData(restorePresets)`), `FeatureViewModels.kt`, and `SettingsScreen.kt` (buttons to clear wardrobe and stay empty, load starter presets, or reset all data).
- **Cleaned Up Repo**: Removed unused leftover Expo `assets/` directory.
- **Verified**: `:shared:testDebugUnitTest :composeApp:assembleRelease -PtargetAbi=arm64-v8a --no-daemon` passed (`BUILD SUCCESSFUL`). Release APK dropped from **18.41 MB** to **3.22 MB** (**-82.5%**).

## 2026-12-28 — Singleton Android Room Database Instance
- **Updated**: `DatabaseBuilder.android.kt` caches `MatchMakerDatabase` behind double-checked locking so `MainActivity.onCreate` reuses a single Room instance across configuration changes / rotations.

## 2026-12-28 — Split SQLite Driver (Android OS vs. iOS Bundled)
- **Updated**: Moved `androidx-sqlite-bundled` from `commonMain` to `iosMain` and added `androidx-sqlite-framework` to `androidMain` in `gradle/libs.versions.toml` and `shared/build.gradle.kts`.
- **Updated**: Switched `DatabaseBuilder.android.kt` to `AndroidSQLiteDriver()`; `DatabaseBuilder.ios.kt` keeps `BundledSQLiteDriver()`.
- **Verified**: `:shared:testDebugUnitTest :composeApp:assembleRelease -PtargetAbi=arm64-v8a --no-daemon` passed (`BUILD SUCCESSFUL`). Release APK dropped from **3.22 MB** to **~1.55 MB** (**-91.6%** from original 18.41 MB).

## 2026-12-28 — GitHub Actions CI/CD Workflows (Android & iOS) & Debug-Signed Releases
- **Added**: `.github/workflows/android-release.yml` — runs `:shared:testDebugUnitTest`, builds debug-signed `arm64-v8a` and `universal` release APKs, quantizes exact APK & component sizes to `$GITHUB_STEP_SUMMARY` and release notes, uploads artifacts, and publishes/updates GitHub Release (`latest` or `v*` tag).
- **Added**: `.github/workflows/ios-release.yml` — builds KMP `Shared.framework` (`iosArm64` + `iosSimulatorArm64`), packages `Shared.xcframework` + `iosApp/`, quantizes framework sizes to `$GITHUB_STEP_SUMMARY` and release notes, uploads artifacts, and appends to GitHub Release.
- **Updated**: `composeApp/build.gradle.kts` sets `signingConfig = signingConfigs.getByName("debug")` on `release` so APKs are directly sideloadable until a release keystore is configured.

## 2026-12-28 — Expanded Multi-Architecture CI Builds (Android & iOS)
- **Android (`android-release.yml`)**: Now builds, quantizes, uploads, and publishes debug-signed release APKs for `arm64-v8a`, `armeabi-v7a`, `x86_64`, and `universal`.
- **iOS (`ios-release.yml`)**: Now builds, quantizes, uploads, and publishes per-architecture `Shared.framework` zips (`iosArm64`, `iosSimulatorArm64`, `iosX64`) plus a universal `Shared.xcframework` merging both simulator slices via `lipo`.
