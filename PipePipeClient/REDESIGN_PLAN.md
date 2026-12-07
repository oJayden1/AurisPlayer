# PipePipeClient × Auris Visual Redesign Plan

> **Status**: Architecture & Design Specification (No code modified yet)  
> **Base Application**: `/home/antigravity/PipePipe/PipePipeClient` ([InfinityLoop1308/PipePipe](https://github.com/InfinityLoop1308/PipePipe))  
> **Design Reference**: `/home/antigravity/Auris` ([OreoMuncher45/Auris](https://github.com/OreoMuncher45/Auris))  
> **License**: GNU General Public License v3.0 (`GPL-3.0`)

---

## License & Attribution Requirements

Both **PipePipe** (`InfinityLoop1308/PipePipe`) and **Auris** (`OreoMuncher45/Auris`) are licensed under **GPL-3.0**. All existing GPL-3.0 license headers in `PipePipeClient` must be preserved untouched, and any newly created or ported Kotlin/Compose files must include a GPL-3.0 header with clear attribution to both upstream projects:

```kotlin
/*
 * Copyright (C) 2026 AurisPlayer Contributors
 *
 * Based on PipePipe by InfinityLoop1308 (https://github.com/InfinityLoop1308/PipePipe)
 * Design language & UI components ported from Auris by OreoMuncher45 (https://github.com/OreoMuncher45/Auris)
 * (including upstream credits to BitChord, Convx Project, and Kyant0/backdrop where applicable).
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
```

Additionally:
- Preserve `LICENSE` (GPL-3.0) at the repository root and update/add a `NOTICE` file crediting `InfinityLoop1308/PipePipe`, `OreoMuncher45/Auris`, `kushagrasinghx/BitChord`, `cosmictaserdev-creator/Convx` (GPL-3.0), and `Kyant0/backdrop` (Apache-2.0) if Liquid Glass / backdrop components are ported.
- Keep all existing NewPipe/PipePipe copyright headers in modified Java/XML files intact.

---

## 1. Auris's Exact Design System

Auris (`com.music.bitchord` / `sharedUi`) implements an Apple Music–inspired, high-contrast iOS/Liquid Glass visual language in Jetpack Compose + Material 3.

### 1.1 Color Palette & Dark/Light Surfaces
Defined in `Auris/app/src/main/java/com/music/bitchord/ui/theme/Theme.kt` and `GlassTintTokens.kt`:

| Token | Dark / AMOLED (`DarkColors`) | Light (`LightColors`) | Usage |
|---|---|---|---|
| `primary` | `#FFFFFFFF` (`Color.White`) | `#FF000000` (`Color.Black`) | Primary ink, active controls |
| `onPrimary` | `#FF000000` (`Color.Black`) | `#FFFFFFFF` (`Color.White`) | Content on primary buttons |
| `background` | `#FF000000` (`Color.Black`) | `#FFFFFFFF` (`Color.White`) | Root canvas (true AMOLED black) |
| `onBackground` | `#FFFFFFFF` | `#FF000000` | Primary text on background |
| `surface` | `#FF0D0D0F` | `#FFF7F7F9` | Elevated cards, sheets, mini-player |
| `onSurface` | `#FFFFFFFF` | `#FF000000` | Primary text on surfaces |
| `surfaceVariant` | `#FF1C1C1E` | `#FFF2F2F7` | Grouped rows, pills, search fields |
| `onSurfaceVariant` | `#FF8E8E93` | `#FF6E6E73` | Secondary/metadata text |
| `outline` | `#FF2C2C2E` | `#FFE5E5EA` | Hairline dividers & thumbnail borders |

**Accents & Liquid Glass Tokens (`GlassTintTokens.kt`)**:
- **Playing / Brand Accent**: `AccentRed = #FFFA2D48`, `PlayingAccent = #FFFB4A62` (currently playing item title & animated bars), `AccentSelectedRedDark = #FFFF453A`, `AccentSelectedRedLight = #FFFF3B30`.
- **Glass Surfaces**: `DefaultSurfaceDark = #FF171717` (`0.50f` alpha), `DefaultSurfaceLight = #FFFBFBFB` (`0.40f` alpha).
- **Glass Puck (active tab pill)**: `DefaultPuckDark = #FF2E2E2E` (`0.80f` alpha), `DefaultPuckLight = #FFD1D1D1` (`0.67f` alpha).
- **Glass Rim / Border**: `BorderDark = #FFFFFFFF` (`0.12f` alpha), `BorderLight = #FF000000` (`0.08f` alpha).
- **Fallback Mesh Gradient (`MeshGradient.kt`)**: `[#FF3A1C71, #FFD76D77, #FF2B5876, #FFFFAF7B]`.

### 1.2 Typography
Defined in `Theme.kt` (`BitChordTypography`) using bundled `SFProDisplay` OTF weights (`sf_pro_display_regular`, `medium`, `semibold`, `bold`, `heavy` in `res/font/`):

| Material3 Slot | Weight | Size | Letter Spacing |
|---|---|---|---|
| `displayLarge` | `W800` (Heavy) | `34.sp` | `-0.8.sp` |
| `headlineLarge` | `W800` (Heavy) | `30.sp` | `-0.7.sp` |
| `headlineMedium` | `W700` (Bold) | `22.sp` | `-0.4.sp` |
| `titleLarge` | `W700` (Bold) | `20.sp` | `-0.3.sp` |
| `titleMedium` | `W600` (SemiBold) | `16.sp` | `-0.2.sp` |
| `bodyLarge` | `W400` (Regular) | `16.sp` | `0.sp` |
| `bodyMedium` | `W400` (Regular) | `14.sp` | `0.sp` |
| `labelMedium` | `W600` (SemiBold) | `12.sp` | `0.sp` |
| `labelSmall` | `W600` (SemiBold) | `11.sp` | `0.sp` |

*(Note: `GlassFoldingNavBar` tab labels use `10.sp`, `Bold` when selected / `Medium` when unselected. If SF Pro cannot be redistributed due to font licensing, use Inter / Plus Jakarta Sans / system sans-serif with identical weights, sizes, and negative tracking.)*

### 1.3 Corner Radii & Shapes
Auris uses generous, component-specific `RoundedCornerShape` radii rather than sharp Material defaults:
- **Full Capsules (`RoundedCornerShape(percent = 50)`)**: Floating bottom nav bar (`NavBarShape`), standalone `MiniPlayer`, queue clear pill, action pills.
- **Bottom Sheets / Drawers**: `RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)` (`DRAWER_SHAPE`), inner grouped rows `16.dp` (`ROW_SHAPE`).
- **Hero / Feature Cards**: `18.dp` (`HeroCard`, `MoodGenreCard`), `20.dp` (`ReplayCard`).
- **Shelf / Grid / Channel Cards**: `12.dp` (`ShelfCard`, `NewShelfCard`, `ServiceCard`).
- **Search Top Result & Landscape Art**: `10.dp`.
- **List Row Thumbnails & Mini-Player Art**: `8.dp` (`ART_CORNER = 8.dp`, `SongRowContent`, `TileShape`) with subtle `thumbnailBorder` (`outline`).
- **Search / Input Fields**: `11.dp` (`PillTextField`, `SearchField`).
- **Full Player Dynamic Sleeve**: Interpolates smoothly between expanded card radius and `8.dp` when docked to the mini-player.

### 1.4 Dynamic Artwork Color Extraction
Implemented in `sharedUi/.../ui/theme/ArtworkPalette.kt` and `ArtworkPixels.android.kt`:
- **Extraction**: Downscales artwork to `128px` non-hardware bitmap (`allowHardware(false)`), runs `androidx.palette.graphics.Palette.from(bitmap).maximumColorCount(24)`.
- **Seeds (`seedOf`)**:
  - `dominant`: highest-population swatch (with `clearFilters()` so dark/monochrome thumbnails aren't dropped).
  - `vibrant`: swatch maximizing `hsl[1] * sqrt(population)`.
  - `edge`: mean RGB of the bottom `18%` (`EDGE_BAND = 0.18f`) of the artwork for seamless seam blending.
  - `topBandLuminance` (top `10%`) & `controlBandLuminance` (bottom `50%`) via WCAG linear relative luminance.
- **Palette Generation (`Seed.toPalette(dark)`)**: Clamps HSL saturation (`CHROMATIC_SATURATION_THRESHOLD = 0.12f` keeps greys neutral) and normalizes lightness (Dark: `background` L=`0.13f`, `wash` L=`0.14f..0.24f`, `elevated` L=`0.22f`, `accent` L=`0.62f..0.78f`; Light: `background` L=`0.91f`, `wash` L=`0.78f..0.90f`, `elevated` L=`0.83f`, `accent` L=`0.30f..0.44f`).
- **Caching & Transitions**: 128-entry LRU `seedCache`; `rememberArtworkPalette` animates color shifts via `tween(260)` (or `snap()` when cached).
- **Backdrops**:
  - `ArtworkMesh` (`ArtworkMeshBackdrop.kt`): Coarse grid bitmap with flipped/rotated lower band for smooth GPU bilinear seam blending.
  - `FullArtworkBlurBackdrop`: Pre-blurs a `128px` bitmap on `Dispatchers.Default` with a vertical black legibility scrim (`0.34f -> 0.48f -> 0.64f`).
  - `MeshGradientBackground` (`MeshGradient.kt`): 4-blob radial gradient with `64.dp` `RenderEffect` blur (API 31+) and `tween(1400)` crossfade.

### 1.5 Bottom Navigation Bar
Implemented in `GlassFoldingNavBar.kt` + `foldingtabbar/`:
- **Geometry**: Floating capsule (`RoundedCornerShape(percent = 50)`), `NavBarRowHeight = 68.dp`, `NavBarSearchBarHeight = 48.dp`, `TabWidth = 88.dp`, `PAGE_GUTTER = 16.dp`, max width `440.dp`, bottom inset `WindowInsets.navigationBars` + `15.dp`.
- **Liquid Glass Effect**: `Modifier.liquidGlass(shape = NavBarShape)` (`GlassEffect.kt`) using `Kyant0/backdrop` (`blur`, `colorControls`, `lens`) with translucent fallback on older APIs.
- **Selection & Folding**: Spring-animated puck (`GlassSpring`: `dampingRatio = 0.72f`, `stiffness = 320f`) with liquid stretch/squash; folds into a compact pill on scroll (`FloatingTabBarScrollConnection`) and docks a `GlassNowPlaying` bar alongside/above it.

### 1.6 Card & Row Layouts
- **Page Gutter**: `16.dp` (`PAGE_GUTTER`).
- **Hero Card (`HomeScreen.kt`)**: `aspectRatio(0.92f)`, `18.dp` radius, bottom gradient scrim (`Transparent -> Black 0.78f`), `titleLarge` + `bodyMedium` (`White 0.72f`).
- **Shelf / Grid Card (`HomeScreen.kt`)**: `150.dp` width (or adaptive grid `min 140.dp`, `12.dp` spacing), `12.dp` radius thumbnail + `10.dp` gap + `titleMedium` (1 line) + `bodyMedium` (`onSurfaceVariant`, 1 line).
- **List Row (`SongRowContent` in `Common.kt`)**: `horizontal = 16.dp, vertical = 4.dp`, `52.dp` thumbnail (`8.dp` radius + `thumbnailBorder`), `14.dp` gap, `titleMedium` + `bodyMedium`, duration (`labelMedium`), and `36.dp` circular `RowMoreButton`.

### 1.7 Player UI Components
- **Mini-Player (`MiniPlayer.kt` / `GlassNowPlaying`)**: Floating capsule (`RoundedCornerShape(percent = 50)`), `HazeMaterials.thin(surface)` or solid `surface`, `0.5.dp` `White.copy(0.10f)` border, `40.dp` artwork (`8.dp` radius), `titleMedium` + `bodyMedium`, Play/Pause + Next controls, swipe-up to expand and horizontal swipe to skip.
- **Full Player (`NowPlayingScreen.kt`, `PlayerControls.kt`, `ThinSlider.kt`)**:
  - `PLAYER_GUTTER = 30.dp`, `PLAYER_MAX_WIDTH = 560.dp`, top drag handle (`38.dp × 5.dp`, `3.dp` radius).
  - Adaptive `LocalPlayerInk` (White on dark artwork, near-black on bright artwork via `controlBandLuminance`).
  - **Scrubber (`ThinSlider.kt`)**: Capsule track with **no thumb knob** (`idleHeight = 7.dp`, expands to `12.dp` on drag with bouncy spring, `34.dp` touch target), `activeColor = White.copy(0.92f)`, `inactiveColor = White.copy(0.26f)`.
  - **Transport (`PlayerControls.kt`)**: Centered Play/Pause (`38.dp` icon / `92.dp` touch target) flanked by Previous/Next (`42.dp` icon, `scaleY = 0.85f`).
  - **Bottom Actions**: `VolumeRow` (`ThinSlider` `6.dp -> 10.dp`) and `PlayerActionRow` (Lyrics / Tabs / Queue toggles).

---

## 2. PipePipeClient's Current UI Structure

`PipePipeClient` (`AGP 9.2.1`, Kotlin `2.3.21`, `minSdk 24`, `targetSdk 36`) is predominantly **XML Views + ViewBinding + AppCompat Fragments**, with **Jetpack Compose (`1.11.3` + Material3 `1.4.0`)** already wired into Gradle and used in 6 files.

### 2.1 Compose vs. Legacy XML Breakdown

| Area | Current Technology | Key Files |
|---|---|---|
| **Theme & Colors** | XML `styles.xml`, `styles_services.xml`, `colors.xml` + dynamic `PluginThemeLoader.kt` + Compose bridge `PipePipeComposeTheme` | `util/ThemeHelper.java`, `plugin/PluginThemeLoader.kt`, `info_list/ComposeItemUiHelper.kt` |
| **Root Shell & Navigation** | XML `FocusAwareDrawerLayout` + `NavigationView` drawer + `FragmentContainerView` (`NavigationHelper.java`) | `MainActivity.java`, `res/layout/activity_main.xml`, `util/NavigationHelper.java` |
| **Home / Main Tabs** | XML `ScrollableTabLayout` + `ViewPager` (`SelectedTabsPagerAdapter`) | `fragments/MainFragment.java`, `res/layout/fragment_main.xml` |
| **Feed & Subscriptions** | XML Fragments + RecyclerView + **Groupie** (`GroupAdapter`) | `local/feed/FeedFragment.kt`, `StreamItem.kt`, `local/subscription/SubscriptionFragment.kt` |
| **Search, Kiosk, Channel, Playlist** | XML Fragments (`BaseListInfoFragment`) + `InfoListAdapter` | `fragments/list/search/SearchFragment.java`, `kiosk/KioskFragment.java`, `channel/ChannelFragment.java`, `playlist/PlaylistFragment.java` |
| **Item Cards (Remote & Local)** | Dual-mode: XML ViewHolders (default) **or** Compose `CommonItem` when `shouldUseExperimentalNewUi` is `true` | `info_list/InfoListAdapter.java`, `ComposeInfoItemHolder.kt`, `ComposeLocalItemHolder.kt`, `ComposeItemUiHelper.kt` |
| **Compose Dialogs** | Jetpack Compose | `SearchFilterDialog.kt`, `HistoryDateFilterDialog.kt`, `CastDialogs.kt` |
| **Mini-Player & Detail Sheet** | XML `CustomBottomSheetBehavior` hosting `VideoDetailFragment` + `video_detail_mini_player.xml` | `fragments/detail/VideoDetailFragment.kt`, `MiniPlayerSheetController.kt`, `DetailPlayerViewHost.kt` |
| **Video Player Chrome** | XML `player.xml` + `ExpandableSurfaceView` + `MarkableSeekBar` (ExoPlayer 2.18.7) | `res/layout/player.xml`, `player/Player.java`, `views/MarkableSeekBar.java`, `player/SponsorBlockController.kt` |
| **Detail Tabs** | XML `ViewPager2` + `TabLayout` (Comments, Related, Description, SponsorBlock, Live Chat) | `DetailTabsController.kt`, `SponsorBlockFragment.java`, `CommentsFragmentContainer.java` |

### 2.2 Core Logic Boundaries (Must Remain Untouched)
1. **PipePipeExtractor**: `ExtractorHelper.java` wraps all `PipePipeExtractor` calls into cached RxJava `Single`s. `VideoDetailViewModel.kt`, `FeedViewModel.kt`, and `SubscriptionViewModel.kt` own extraction state and Room persistence.
2. **Playback Engine**: `PlayerService.java` / `PlayerServiceForAuto.java` and `PlayerHolder.java` manage the ExoPlayer 2 (`2.18.7`) lifecycle, `SourceResolver.kt`, `MediaSourceBuilder.kt`, `PlayerQualityResolver.kt`, `PlayerQueueController.kt`, `PlayerErrorHandler.kt`, and `SabrBackoffCoordinator.java`.
3. **SponsorBlock**: `SponsorBlockController.kt` owns auto-skip, grace periods, un-skip state, and category modes; `DetailSponsorBlock.kt` + `SponsorBlockDataManager.java` handle segment submission and caching; `MarkableSeekBar` renders SponsorBlock segment overlays onto the seekbar `LayerDrawable`.

---

## 3. Concrete 3-Phase Implementation Plan

> **Guiding Principle**: Refactor **presentation only** (Compose themes, card composables, navigation chrome, and player overlay views). Never alter `ExtractorHelper`, `PipePipeExtractor`, `PlayerService`, `SourceResolver`, `PlayerQueueController`, or `SponsorBlockController` business logic.

### Phase 1: Theme, Typography & Dynamic Artwork Colors
**Goal**: Establish Auris's AMOLED Dark / crisp Light palette, typography, corner radii, and `ArtworkPalette` extraction inside `PipePipeClient` without breaking `PluginThemeLoader` or existing XML screens.

1. **Dependencies (`app/build.gradle`)**:
   - Add `androidx.palette:palette-ktx` for artwork color extraction.
   - *(Optional for Phase 2/3 Liquid Glass)* Add `dev.chrisbanes.haze:haze` or port `backdrop` blur/glass modifiers with API 31+ `RenderEffect` fallback.
2. **Auris Design Tokens Package (`org.schabi.newpipe.ui.theme`)**:
   - Create `AurisColors.kt`, `AurisTypography.kt`, and `AurisShapes.kt` mirroring Auris's exact `DarkColors` (`#000000` background, `#0D0D0F` surface, `#1C1C1E` surfaceVariant, `#8E8E93` onSurfaceVariant, `#2C2C2E` outline), `LightColors` (`#FFFFFF`, `#F7F7F9`, `#F2F2F7`, `#6E6E73`, `#E5E5EA`), `PlayingAccent` (`#FB4A62`), and `SFProDisplay`-equivalent type scale.
   - Update `res/values/styles.xml`, `colors.xml`, and `values-night/colors.xml` so XML surfaces (`windowBackground`, `card_item_background_color`, `border_color`, `contrast_background_color`) align with Auris's AMOLED Dark (`#000000` / `#0D0D0F`) and Light (`#FFFFFF` / `#F7F7F9`) tokens, while preserving `styles_services.xml` and `PluginThemeLoader.kt` compatibility.
   - Upgrade `PipePipeComposeTheme` in `ComposeItemUiHelper.kt` to provide `AurisColors`, `AurisTypography`, and `AurisShapes` via `CompositionLocalProvider`.
3. **Dynamic Artwork Color Extraction (`org.schabi.newpipe.ui.theme.ArtworkPalette.kt`)**:
   - Port Auris's `ArtworkPalette` (`SWATCH_COUNT = 24`, `EDGE_BAND = 0.18f`, `TOP_BAND = 0.10f`, `CONTROL_BAND_START = 0.50f`, 128-entry LRU `seedCache`, `tween(260)` animation) using `Picasso` bitmap loading (since `PipePipeClient` uses Picasso 2.8, not Coil).
   - Expose `rememberArtworkPalette(thumbnailUrl, isDark)` for use in Video Detail headers, Mini-Player, and Full Player backdrops.

### Phase 2: Navigation Shell & Feed / Search / Subscription Cards
**Goal**: Replace PipePipe's dated top/side chrome and XML list rows with Auris's floating pill navigation bar and card language, while keeping `MainActivity`, `NavigationHelper`, `FeedViewModel`, and `InfoListAdapter` intact.

1. **Enable & Restyle Compose Item Cards (`ComposeItemUiHelper.kt`, `ComposeInfoItemHolder.kt`, `ComposeLocalItemHolder.kt`)**:
   - Default `shouldUseExperimentalNewUi` (`ThemeHelper.java`) to `true` (or introduce an Auris UI theme toggle) so `InfoListAdapter` and `LocalItemListAdapter` render Compose cards across Search, Kiosk, Channel, Playlist, Bookmarks, and History.
   - Restyle `CommonItem` in `ComposeItemUiHelper.kt` to match Auris's card specs:
     - **List rows**: `16.dp` horizontal padding, `8.dp` rounded thumbnails with `1.dp` `outline` border, `titleMedium` (`W600`, `16.sp`) + `bodyMedium` (`14.sp`, `onSurfaceVariant`), duration pill, and `36.dp` circular overflow button.
     - **Grid / Feed cards**: `12.dp` rounded thumbnails (`16:9` for video streams, `1:1` for audio/channels/playlists), `10.dp` spacing, clean 2-line title + single-line metadata.
     - **Hero / Featured cards** (Kiosk/Trending top item): `18.dp` corners with bottom gradient scrim (`Transparent -> Black 0.78f`).
   - Migrate `StreamItem.kt` (Groupie item in `FeedFragment.kt`) and `ChannelItem.kt` (`SubscriptionFragment.kt`) to use `ComposeView` backed by the same Auris Compose card composables so Feed & Subscriptions match Search/Kiosk seamlessly.
2. **Floating Pill Bottom Navigation (`MainActivity.java`, `MainFragment.java`)**:
   - Add a Compose overlay (`ComposeView`) in `activity_main.xml` / `fragment_main.xml` rendering an Auris-style floating capsule `NavigationBar` (`RoundedCornerShape(percent = 50)`, `68.dp` height, `16.dp` horizontal gutter, translucent/glass surface with `0.5.dp` border, spring-animated selection puck).
   - Wire tab clicks directly to `MainFragment`'s `SelectedTabsPagerAdapter` / `NavigationHelper` and preserve the existing `DrawerLayout` (`setupDrawer()`) for service switching, downloads, and settings so zero navigation features are lost.
3. **Search Bar & Filter Chrome (`SearchFragment.java`)**:
   - Style the search input as Auris's `11.dp` rounded `SearchField` (`surfaceVariant` fill) and keep `SearchFilterDialog.kt` (already Compose) aligned with `AurisColors` and `26.dp` sheet corners.

### Phase 3: Mini-Player & Video Player Chrome
**Goal**: Port Auris's floating capsule Mini-Player, `ArtworkPalette` backdrop, and `ThinSlider` / transport aesthetic to `VideoDetailFragment` and `Player` without touching ExoPlayer, `PlayerService`, or `SponsorBlockController`.

1. **Floating Capsule Mini-Player (`MiniPlayerSheetController.kt`, `video_detail_mini_player.xml`)**:
   - Replace the docked rectangular `@id/overlay_layout` with a `ComposeView` capsule (`RoundedCornerShape(percent = 50)`, `16.dp` horizontal margin, `40.dp` artwork with `8.dp` corners, `titleMedium` + `bodyMedium`, Play/Pause + Queue/Close buttons, subtle `ArtworkPalette` tint or translucent surface).
   - Keep `CustomBottomSheetBehavior` and `MiniPlayerSheetController.kt` state machine (`STATE_EXPANDED` / `STATE_COLLAPSED` / `STATE_HIDDEN`) unchanged so swipe-to-expand, back-stack auto-collapse, and `DetailPlayerViewHost` surface parenting remain rock-solid.
2. **Video Detail Sheet & Dynamic Backdrop (`fragment_video_detail.xml`, `DetailHeaderBinder.kt`, `DetailTabsController.kt`)**:
   - Apply `26.dp` top corners to the expanded detail sheet and tint the header/appbar subtly using `ArtworkPalette.background` / `wash` extracted from the video thumbnail.
   - Style `DetailActions.kt` (Like, Dislike, Share, Download, Bookmark, Background, Popup) as Auris-style `surfaceVariant` capsule/pill buttons (`RoundedCornerShape(percent = 50)`).
   - Restyle `TabLayout` indicator for Comments / Related / Description / SponsorBlock / Live Chat using Auris's `16.dp` pill indicator and `SFProDisplay` `W600` labels.
3. **Video Player Overlay & SponsorBlock-Safe Seekbar (`player.xml`, `MarkableSeekBar.java`, `PlayerGestureController.kt`)**:
   - Restyle `player.xml` transport controls (`playPauseButton`, `playPreviousButton`, `playNextButton`, `qualityTextView`, `playbackSpeed`, fullscreen toggle) with Auris's clean high-contrast white/adaptive-ink iconography (`42.dp` skip icons with `0.85f` height scale, `38.dp` play icon, `11.sp`–`12.sp` `labelMedium` pills for quality/speed).
   - **SponsorBlock-Safe Seekbar**: Retain `MarkableSeekBar` (`views/MarkableSeekBar.java`) and its `LayerDrawable` segment-marking API (`SeekBarMarker`) so SponsorBlock segments and chapters continue to render accurately. Update `MarkableSeekBar`'s track/progress drawables to Auris's `ThinSlider` proportions (`7.dp` idle capsule track, `12.dp` active/scrubbing height, `White 0.92f` active / `White 0.26f` inactive, minimal or hidden thumb knob when idle).
   - Keep `SponsorBlockController.kt` un-skip/skip overlay buttons (`player.xml:873, 909`) and `PlayerGestureController.kt` brightness/volume/fast-seek overlays functionally identical, restyling only their background pills to `surface` (`0.80f` alpha) with `RoundedCornerShape(percent = 50)`.

---

## Verification & Rollout Strategy
- **Phase 1**: Verify `./gradlew :app:assembleDebug` succeeds; verify `LightTheme`, `DarkTheme`, `BlackTheme`, and `PluginThemeLoader` still switch cleanly without crashes.
- **Phase 2**: Verify all `InfoItem` and `LocalItem` types (Stream, Channel, Playlist, Comment) render in Feed, Search, Kiosk, Subscriptions, and History, and that `TabsManager` tab reordering works with the floating bottom bar.
- **Phase 3**: Verify `VideoDetailFragment` expand/collapse, fullscreen rotation (no surface recreation), background/popup player handoff, and `MarkableSeekBar` SponsorBlock segment rendering + auto/manual skip.
