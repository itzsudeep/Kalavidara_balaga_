# Kalavidara-Balaga UI/UX Design

## Product Goal

Kalavidara-Balaga should feel like a professional talent marketplace for Karnataka folk troupes. The app must help event planners quickly find authentic performers, compare profiles, view proof of past performances, and contact a troupe lead without confusion.

## Primary Users

### Event Planner

- Wants to find reliable folk artists for weddings, festivals, college events, public functions, and cultural programs.
- Needs fast search, clear contact information, location, equipment details, and performance photos.

### Troupe Lead

- Wants more work throughout the year.
- Needs a simple way to present troupe details, art form, service area, equipment, and portfolio.

## Core User Flow

1. User opens the app.
2. User searches or filters by district and art type.
3. User views matching troupe cards.
4. User opens a troupe profile.
5. User checks gallery, equipment, service area, and contact details.
6. User taps the call button to start a booking inquiry.

## Information Architecture

- Home
  - Search bar
  - District filter
  - Art type filter
  - Recommended troupes
  - Recently added troupes
- Troupe Profile
  - Group photo
  - Troupe name
  - Art form
  - District and service area
  - Lead contact
  - Equipment list
  - Portfolio preview
  - Call button
- Gallery
  - Staggered photo grid
  - Simulated video thumbnails
- Register Troupe
  - Troupe name
  - Art form
  - District
  - Lead contact
  - Equipment
  - Photos/videos
- Impact/About
  - Cultural preservation
  - Employment support
  - Karnataka folk art visibility

## Screen 1: Home / Artist Search

Purpose: Let event planners discover troupes quickly.

Key UI elements:

- App title: Kalavidara-Balaga
- Search input: "Search art, troupe, district"
- District dropdown
- Art type dropdown or chips
- Result cards with:
  - Troupe image
  - Troupe name
  - Art form
  - District
  - Short trust detail, such as "12 members" or "Own sound system"
  - Quick call icon

UX notes:

- Keep filters at the top because search is the main success criterion.
- Show loading placeholders for troupe cards on slow networks.
- Use cached thumbnails for faster loading.

## Screen 2: Troupe Profile

Purpose: Help the planner decide if the troupe is suitable.

Key UI elements:

- Large group photo
- Troupe name and art form
- District and service area
- Lead contact
- Equipment list
- Portfolio preview
- Sticky "Call Lead" button near the bottom

UX notes:

- Make the call action obvious.
- Use sections with short labels so details are easy to scan.
- Show important booking facts before long descriptions.

## Screen 3: Portfolio Gallery

Purpose: Build confidence through visual proof of performance quality.

Key UI elements:

- Staggered grid photo layout
- Video thumbnails with play icon
- Captions such as "Wedding procession, Mysuru"

Technical note:

- Android implementation can use RecyclerView with StaggeredGridLayoutManager.

## Screen 4: Register Troupe

Purpose: Allow artists to create a professional performance profile.

Key UI elements:

- Step-based form
- Upload group photo
- Add gallery photos
- Add art type
- Add district and service area
- Add equipment
- Add contact number

UX notes:

- Use simple language, not corporate wording.
- Keep required fields clear.
- Save draft data locally if the network is weak.

## Visual Style

### Mood

Vibrant, rooted, professional, and trustworthy.

### Color Palette

- Deep folk red: `#9E1B32`
- Turmeric yellow: `#F4B400`
- Leaf green: `#2E7D32`
- Indigo blue: `#1E4E8C`
- Charcoal text: `#231F20`
- Warm surface: `#FFF8EA`
- Border brown: `#8A5A2B`

### Texture Direction

- Use subtle handloom-style stripes.
- Use small rangoli-inspired borders.
- Avoid heavy background patterns behind important text.

### Typography

- Headings: bold, clear, compact.
- Body text: simple and readable.
- Avoid decorative fonts for long text.

## Components

### Troupe Card

- Image thumbnail
- Art form tag
- Troupe name
- District
- Equipment or member count
- Call icon button

### Filter Bar

- Search input
- District selector
- Art type selector
- Clear filters action

### Profile Section

- Section label
- Short content
- Optional icon

### Booking Button

- Primary action text: "Call Lead"
- Use phone icon.
- Opens Android dialer using Intent.

## Accessibility

- Maintain strong text contrast.
- Use labels for icons.
- Do not rely only on color for filters or status.
- Keep tap targets at least 48dp.
- Support Kannada and English text in future versions.

## Performance UX

- Use compressed images.
- Load thumbnails before full-size gallery images.
- Cache Firestore results locally.
- Add Firestore indexes for district and art type.
- Show skeleton loading cards on slow networks.

## First Android Build Recommendation

Start with these screens first:

1. Home search screen
2. Troupe list
3. Troupe profile
4. Call action
5. Gallery

Registration and admin features can come after the main discovery flow works well.
