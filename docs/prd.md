# Product Requirements Document (PRD)
## Togalu-Gombe: Digital Shadow-Theater Companion
### Android App — GenAI-Powered Cultural Preservation Platform

---

**Version:** 1.0  
**Status:** Draft  
**Domain:** Cultural Tech / EdTech / Folk Arts Preservation  
**Target Platform:** Android (API 26+)  
**Language Support:** Kannada, English  

---

## Table of Contents

1. [Executive Summary](#1-executive-summary)
2. [Problem Statement](#2-problem-statement)
3. [Vision & Product Goals](#3-vision--product-goals)
4. [Target Users](#4-target-users)
5. [Feature Specification](#5-feature-specification)
6. [Technical Architecture](#6-technical-architecture)
7. [Data Models](#7-data-models)
8. [Screen & Navigation Flow](#8-screen--navigation-flow)
9. [Non-Functional Requirements](#9-non-functional-requirements)
10. [Success Criteria](#10-success-criteria)
11. [Phase Plan](#11-phase-plan)
12. [Master Build Prompt](#12-master-build-prompt)

---

## 1. Executive Summary

Togalu-Gombe is an Android application designed as a **Digital Shadow-Theater Companion** for Togalu Gombeyaata (Leather Puppetry), one of Karnataka's oldest visual art forms. The app bridges the generational gap by providing real-time scene subtitles, character guides, artist connections, and cultural education — all rendered in a dark, shadow-theater-inspired UI in both Kannada and English.

---

## 2. Problem Statement

- **Art form at risk:** Togalu Gombeyaata performances are narrated in Old Kannada, inaccessible to younger audiences.
- **Language barrier:** The dialect and pacing of traditional performances alienate the digital generation.
- **Zero digital companion:** No existing app provides scene-by-scene context or character identification for live performances.
- **Artisan economic gap:** Puppet craftsmen have no digital marketplace or discovery channel.
- **Cultural amnesia:** Without engagement tools, younger audiences disengage permanently.

---

## 3. Vision & Product Goals

**Product Vision:** A real-time cultural bridge app that makes Togalu Gombeyaata accessible, educational, and economically viable for the 21st century.

| Goal | Description |
|------|-------------|
| Artistic Innovation | Use GenAI to eliminate the generation gap in folk arts |
| Handicraft Support | Create a digital market for miniature puppets as home décor |
| Cultural Literacy | Keep epic stories (Ramayana, Mahabharata, etc.) relevant to digital natives |

---

## 4. Target Users

| Persona | Description |
|---------|-------------|
| Young Audience (13–28) | Attends shows with parents/school; needs real-time Kannada/English subtitles |
| Cultural Enthusiast (25–50) | Interested in folk arts; wants character symbolism and story depth |
| Student/Researcher | Needs history, craft process, and documented character lore |
| Artisan/Craftsman | Wants to list workshops and sell miniature puppets |
| Tourist | Needs English-first orientation to the art form |

---

## 5. Feature Specification

### 5.1 Live Assist (Core Feature)

**Description:** Real-time scene-by-scene guide for ongoing Togalu Gombeyaata performances.

**User Flow:**
1. User opens Live Assist tab
2. Selects the play (e.g., Ramayana, Mahabharata, Yakshagana-adjacent stories)
3. App displays current scene summary with character list
4. User manually swipes to the next scene (manual swipe required per success criteria)
5. Summary renders in both Kannada and English

**Requirements:**
- Scene database must cover minimum 5 canonical plays at launch
- Each scene: title, summary (≤ 150 words), characters present, emotional tone tag
- Manual swipe navigation (no auto-advance)
- Offline-capable (scenes pre-downloaded)
- Progress indicator showing scene X of Y
- Kannada Unicode rendering (Noto Sans Kannada font)

---

### 5.2 Puppet Scan (Simulated AR)

**Description:** Simulated point-and-identify feature for puppets. User points camera at a puppet; app identifies it and displays its name, powers, and story role.

**User Flow:**
1. User taps Puppet Scan tab
2. Camera viewfinder activates (or gallery pick option)
3. Simulated AI recognition returns puppet identity (pattern/color matching or GenAI vision API)
4. Detail screen shows: Name (Kannada + English), Powers/Attributes, Story Role, Associated Play

**Requirements:**
- Minimum 20 puppet profiles at launch
- Each profile: name, Kannada name, visual description, symbolic meaning, powers, associated plays
- Zoomable high-res images with perforation detail visible (success criteria)
- Fallback: manual browse gallery if camera scan fails
- GenAI integration optional at v1; simulated matching acceptable

---

### 5.3 Artist Connect

**Description:** Marketplace/directory for puppet artisans to list workshops and sell miniature puppets.

**User Flow:**
1. User taps Artist Connect tab
2. Browses artisan profiles with rating, location, specialty
3. Views workshop listings (date, type, price)
4. Books a workshop or purchases a miniature puppet (external link / in-app form)

**Requirements:**
- Artisan profile: name, photo, village/city, specialty, years of experience
- Workshop listing: title, date, duration, price, seats available, booking CTA
- Product listing: puppet name, photo, price, material, dimensions, buy CTA
- Admin CMS or Firebase-based backend for artisan self-listing
- No in-app payment at v1; redirect to WhatsApp/external payment

---

### 5.4 History Feed

**Description:** Short-form educational video feed about the craft process — leather curing, dyeing, puppet-making stages.

**User Flow:**
1. User opens History Feed tab
2. Vertical scroll feed of short video cards (30–120 sec)
3. Tap to play using ExoPlayer
4. Each video has: title, duration, topic tag, Kannada/English toggle for caption

**Requirements:**
- ExoPlayer for all video playback
- Minimum 10 videos at launch
- Videos hosted on Firebase Storage or CDN
- Topics: leather curing, natural dyeing, puppet structure, performance technique, artisan biography
- Caption overlay in Kannada or English (user toggle)
- Offline: cache last 3 watched videos

---

## 6. Technical Architecture

### 6.1 Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Kotlin |
| Min SDK | API 26 (Android 8.0) |
| Architecture | MVVM + Clean Architecture |
| DI | Hilt |
| Navigation | Jetpack Navigation Component |
| UI | Jetpack Compose (Dark Theme only) |
| Local DB | Room |
| Remote DB | Firebase Firestore |
| Auth | Firebase Anonymous + Google Sign-In |
| Storage | Firebase Storage |
| Video | ExoPlayer (Media3) |
| Image Loading | Coil |
| GenAI | Google Gemini Vision API (Puppet Scan) |
| Fonts | Noto Sans Kannada, Noto Serif Kannada |
| State | StateFlow + ViewModel |
| Network | Retrofit + OkHttp |

### 6.2 Architecture Diagram

```
UI Layer (Compose Screens)
        │
        ▼
ViewModel (StateFlow)
        │
        ▼
Use Cases (Domain Layer)
        │
        ▼
Repository (Interface)
        │
    ┌───┴────────────┐
    ▼                ▼
Room DB          Firebase / Gemini API
(Offline Cache)  (Remote Source)
```

### 6.3 UI Theme

- **Theme:** Dark-only (no light mode)
- **Primary Background:** `#0D0D0D` (near-black, shadow-theater feel)
- **Accent Color:** `#C8860A` (aged gold — leather aesthetic)
- **Secondary Accent:** `#8B1A1A` (deep crimson — traditional puppet border color)
- **Text Primary:** `#F5E6C8` (aged parchment white)
- **Text Secondary:** `#9E8A70`
- **Font:** Noto Sans Kannada (for Kannada), Inter (for English)
- **Card Elevation:** Subtle shadow with gold border stroke

---

## 7. Data Models

### 7.1 Play

```kotlin
data class Play(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val description: String,
    val totalScenes: Int,
    val coverImageUrl: String
)
```

### 7.2 Scene

```kotlin
data class Scene(
    val id: String,
    val playId: String,
    val sceneNumber: Int,
    val titleEn: String,
    val titleKn: String,
    val summaryEn: String,
    val summaryKn: String,
    val charactersPresent: List<String>, // puppet IDs
    val emotionalTone: String // e.g., "heroic", "tragic", "comic"
)
```

### 7.3 Puppet

```kotlin
data class Puppet(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val powersEn: String,
    val powersKn: String,
    val symbolism: String,
    val associatedPlays: List<String>,
    val imageUrls: List<String>, // multiple angles, high-res
    val perforationDetail: String
)
```

### 7.4 Artisan

```kotlin
data class Artisan(
    val id: String,
    val name: String,
    val village: String,
    val specialty: String,
    val yearsExperience: Int,
    val photoUrl: String,
    val contactWhatsApp: String,
    val workshops: List<Workshop>,
    val products: List<MiniaturePuppet>
)
```

### 7.5 HistoryVideo

```kotlin
data class HistoryVideo(
    val id: String,
    val titleEn: String,
    val titleKn: String,
    val videoUrl: String,
    val thumbnailUrl: String,
    val durationSeconds: Int,
    val topicTag: String,
    val captionUrlEn: String,
    val captionUrlKn: String
)
```

---

## 8. Screen & Navigation Flow

```
SplashScreen
    │
    ▼
OnboardingScreen (first launch only — language select)
    │
    ▼
HomeScreen (Bottom Nav: 4 tabs)
    ├── LiveAssist Tab
    │       ├── PlaySelectionScreen
    │       └── SceneViewerScreen (swipe navigation)
    ├── PuppetScan Tab
    │       ├── CameraViewfinderScreen
    │       ├── PuppetResultScreen
    │       └── PuppetGalleryScreen (browse all)
    ├── ArtistConnect Tab
    │       ├── ArtisanListScreen
    │       ├── ArtisanDetailScreen
    │       ├── WorkshopDetailScreen
    │       └── ProductDetailScreen
    └── HistoryFeed Tab
            ├── VideoFeedScreen
            └── VideoPlayerScreen (ExoPlayer fullscreen)
```

---

## 9. Non-Functional Requirements

| Category | Requirement |
|----------|-------------|
| Offline Support | Live Assist and Puppet Gallery fully offline after first load |
| Language | Full Kannada Unicode support; all screens bilingual |
| Performance | Cold start < 2.5s; scene swipe < 100ms |
| Accessibility | Content descriptions on all images; minimum 14sp text |
| Security | No PII collected without consent; Firebase rules restrict writes |
| Storage | App size < 50MB base; assets lazy-loaded |
| Video | Adaptive streaming; graceful fallback on slow network |
| Crash Rate | < 0.5% sessions |

---

## 10. Success Criteria

| ID | Criterion | Verification Method |
|----|-----------|-------------------|
| SC-01 | Live Assist allows manual scene swipe | Manual QA on 3 devices |
| SC-02 | Puppet Gallery shows zoomable images with perforation detail | Visual inspection, pinch-zoom functional |
| SC-03 | UI fully available in Kannada | String resource audit, native speaker review |
| SC-04 | ExoPlayer plays History Feed videos without crash | Automated + manual test |
| SC-05 | Artist Connect lists minimum 5 artisans at launch | Data entry checklist |
| SC-06 | App runs offline for Live Assist and Puppet Gallery | Airplane mode test |
| SC-07 | Dark theme renders correctly on OLED and non-OLED screens | Device matrix test |

---

## 11. Phase Plan

| Phase | Scope | Deliverable |
|-------|-------|-------------|
| Phase 1 | Project setup, architecture skeleton, theme, navigation shell, Room + Firebase config | Compilable app with nav and dark theme |
| Phase 2 | Live Assist: Play selection screen, Scene Viewer with swipe, bilingual content, Room cache | Fully functional Live Assist tab |
| Phase 3 | Puppet Gallery: browse screen, detail screen, zoomable image, bilingual data | Fully functional Puppet Gallery |
| Phase 4 | Puppet Scan: Camera viewfinder, simulated match logic, result screen | Puppet Scan tab working end-to-end |
| Phase 5 | History Feed: ExoPlayer integration, video feed UI, caption toggle, cache | History Feed tab working |
| Phase 6 | Artist Connect: Artisan list, detail, workshop, product screens | Artist Connect tab working |
| Phase 7 | Polish: onboarding, splash, language toggle persistence, accessibility, error states | Production-ready UI |
| Phase 8 | Testing: unit tests (ViewModels, UseCases), integration tests, device matrix QA | Test coverage ≥ 70% |

---

## 12. Master Build Prompt

> Copy the block below verbatim into your AI coding agent (Claude Code, Cursor, Aider, etc.) with this PRD as context.

---

```
You are a senior Android engineer. You have been given a complete PRD for the Togalu-Gombe Android app. Your task is to build the entire application from scratch, phase by phase, without stopping until all phases are complete.

CONTEXT: Read the full PRD document. Every decision — architecture, naming, colors, data models, navigation, features — must conform to the PRD. Do not deviate.

EXECUTION RULES:
- Work phase by phase in strict order: Phase 1 → Phase 2 → ... → Phase 8.
- After completing each phase, print a single line: "PHASE [N] COMPLETE" then immediately begin the next phase.
- Do not ask for confirmation between phases.
- Do not stop, summarize, or wait for input at any point.
- Do not skip any phase.
- Do not stop until you print "PHASE 8 COMPLETE — BUILD DONE".

TECHNICAL CONSTRAINTS (non-negotiable):
- Language: Kotlin only. No Java.
- UI: Jetpack Compose only. No XML layouts.
- Architecture: MVVM + Clean Architecture. Separate data / domain / presentation layers.
- DI: Hilt throughout.
- Navigation: Jetpack Navigation Component with bottom nav (4 tabs).
- Theme: Dark-only. Background #0D0D0D, accent #C8870A, text #F5E6C8. No light mode.
- Fonts: Noto Sans Kannada for Kannada text, Inter for English.
- Local DB: Room for offline caching of scenes and puppet data.
- Remote: Firebase Firestore + Firebase Storage.
- Video: ExoPlayer (Media3) in History Feed.
- Image loading: Coil.
- All screens bilingual: Kannada + English. Language toggle persists via DataStore.
- Min SDK: 26. Target SDK: 34.

PHASE-BY-PHASE INSTRUCTIONS:

PHASE 1 — Foundation:
Create the full project structure: app module, gradle config with all dependencies (Compose BOM, Hilt, Navigation, Room, Firebase, ExoPlayer, Coil, Retrofit). Set up Hilt application class. Create the dark theme (colors, typography, shapes) in Compose. Build the bottom navigation shell with 4 tabs: LiveAssist, PuppetScan, ArtistConnect, HistoryFeed. Each tab shows a placeholder screen. Set up NavGraph. Configure Room database and Firebase. Print "PHASE 1 COMPLETE".

PHASE 2 — Live Assist:
Implement the full Live Assist feature. PlaySelectionScreen: grid of plays fetched from Firestore, cached in Room. SceneViewerScreen: horizontal swipe pager (Accompanist Pager or Compose Pager), each page shows scene title and summary in both Kannada and English, character list, emotional tone badge, scene X/Y progress. Manual swipe only — no auto-advance. Scenes load from Room cache (seeded from Firestore on first launch). Build Play and Scene Room entities, DAOs, repository, use cases, and ViewModel. Print "PHASE 2 COMPLETE".

PHASE 3 — Puppet Gallery:
Implement PuppetGalleryScreen: grid of puppet cards with Kannada and English name. PuppetDetailScreen: full-screen pinch-to-zoom image (Coil + transformable modifier), perforation detail note, name, powers, symbolism, associated plays — all bilingual. Puppet data seeded from Firestore into Room on first launch. Build Puppet Room entity, DAO, repository, use case, ViewModel. Print "PHASE 3 COMPLETE".

PHASE 4 — Puppet Scan:
Implement PuppetScanScreen: CameraX camera preview composable. On capture, send image to Gemini Vision API with prompt: "Identify this Togalu Gombe leather puppet. Return its name in Kannada and English, its symbolic powers, and its associated play." Parse response and navigate to PuppetResultScreen showing the match. If Gemini fails or confidence is low, show a fallback: "Could not identify — browse gallery" button that navigates to PuppetGalleryScreen. Print "PHASE 4 COMPLETE".

PHASE 5 — History Feed:
Implement HistoryFeedScreen: lazy vertical list of video cards. Each card: thumbnail (Coil), title (bilingual), duration, topic tag. On tap: navigate to VideoPlayerScreen with ExoPlayer (Media3) full-screen player, caption overlay toggle (Kannada / English), back navigation. Videos streamed from Firebase Storage URLs stored in Firestore. Cache last 3 watched videos locally. Print "PHASE 5 COMPLETE".

PHASE 6 — Artist Connect:
Implement ArtisanListScreen: list of artisan cards (name, village, specialty, photo). ArtisanDetailScreen: full profile with workshops list and miniature products list. WorkshopDetailScreen: title, date, price, seats, "Book via WhatsApp" CTA (Intent to WhatsApp with pre-filled message). ProductDetailScreen: puppet photo, price, material, dimensions, "Buy via WhatsApp" CTA. All data from Firestore. Print "PHASE 6 COMPLETE".

PHASE 7 — Polish:
Add SplashScreen with app logo (1.5s). Add OnboardingScreen (first launch): 3 slides explaining app features + language selection (Kannada / English) stored in DataStore. Add language toggle in app settings (top bar icon). Add empty states for all list screens. Add error states with retry for all network calls. Add loading skeletons (shimmer effect using Compose animations) for all list screens. Ensure all images have contentDescription in both languages. Print "PHASE 7 COMPLETE".

PHASE 8 — Testing:
Write unit tests for all ViewModels using JUnit 4 + Turbine for StateFlow. Write unit tests for all Use Cases with mock repositories. Write integration tests for Room DAOs. Ensure test coverage ≥ 70% on domain and data layers. Fix any compilation errors or test failures before marking done. Print "PHASE 8 COMPLETE — BUILD DONE".

BEGIN NOW. Start Phase 1 immediately.
```

---

*PRD Version 1.0 — Togalu-Gombe Digital Shadow-Theater Companion*
