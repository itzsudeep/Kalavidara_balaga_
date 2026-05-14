# Firebase Firestore Setup

The app currently runs with `LocalArtistRepository` so it can be opened and reviewed without a Firebase project. To connect the searchable artist directory to Firestore:

1. Create a Firebase Android app with package name `com.example.kalavidarabalaga`.
2. Download `google-services.json` and place it in `app/`.
3. Add the Google Services plugin and Firestore dependency in Gradle.
4. Replace `LocalArtistRepository()` in `MainActivity.kt` with a Firestore-backed repository.

Recommended collection: `troupes`

Each troupe document should include:

```json
{
  "name": "Shree Mailara Dollu Sangha",
  "artType": "Dollu Kunitha",
  "district": "Mandya",
  "leadName": "Ramesh Gowda",
  "phone": "9876543210",
  "serviceArea": "Mandya, Mysuru, Ramanagara, Bengaluru, Hassan",
  "description": "Traditional drum performance troupe available for weddings and festivals.",
  "memberCount": "12",
  "rating": "4.8",
  "responseTime": "Usually replies in 20 minutes",
  "bookingNote": "Best for grand entries, temple festivals, college cultural days, and processions.",
  "equipment": ["10 Dollu drums", "Costumes", "Own sound system", "Transport support"],
  "eventTypes": ["Wedding", "Festival", "College", "Temple"],
  "galleryItems": [
    {
      "caption": "Temple festival",
      "venue": "Mandya",
      "video": false,
      "tall": true
    }
  ]
}
```

Create composite indexes for:

- `district` ascending + `artType` ascending
- `artType` ascending + `district` ascending

For quick loading on slow networks, enable Firestore offline persistence and keep the same repository callback pattern used by `ArtistRepository`.
