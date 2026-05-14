package com.example.kalavidarabalaga

import java.util.Locale

data class Troupe(
    val name: String,
    val artType: String,
    val district: String,
    val leadName: String,
    val phone: String,
    val serviceArea: String,
    val description: String,
    val memberCount: String,
    val rating: String,
    val responseTime: String,
    val bookingNote: String,
    val equipment: List<String>,
    val eventTypes: List<String>,
    val galleryItems: List<GalleryItem>
) {
    fun matches(query: String, districtFilter: String, artFilter: String): Boolean {
        val normalizedQuery = query.trim().lowercase(Locale.US)
        val queryMatches = normalizedQuery.isEmpty() ||
            name.lowercase(Locale.US).contains(normalizedQuery) ||
            artType.lowercase(Locale.US).contains(normalizedQuery) ||
            district.lowercase(Locale.US).contains(normalizedQuery) ||
            serviceArea.lowercase(Locale.US).contains(normalizedQuery) ||
            leadName.lowercase(Locale.US).contains(normalizedQuery)

        val districtMatches = districtFilter == "All districts" || district == districtFilter
        val artMatches = artFilter == "All art types" || artType == artFilter
        return queryMatches && districtMatches && artMatches
    }

    companion object {
        fun sampleData(): List<Troupe> = listOf(
            Troupe(
                name = "Shree Mailara Dollu Sangha",
                artType = "Dollu Kunitha",
                district = "Mandya",
                leadName = "Ramesh Gowda",
                phone = "9876543210",
                serviceArea = "Mandya, Mysuru, Ramanagara, Bengaluru, Hassan",
                description = "Traditional drum performance troupe available for weddings, festivals, temple events, and cultural programs.",
                memberCount = "12",
                rating = "4.8",
                responseTime = "Usually replies in 20 minutes",
                bookingNote = "Best for grand entries, temple festivals, college cultural days, and processions.",
                equipment = listOf("10 Dollu drums", "Costumes", "Own sound system", "Transport support"),
                eventTypes = listOf("Wedding", "Festival", "College", "Temple"),
                galleryItems = listOf(
                    GalleryItem("Temple festival", "Mandya", video = false, tall = true),
                    GalleryItem("Wedding entrance video", "Ramanagara", video = true, tall = false),
                    GalleryItem("College cultural program", "Bengaluru", video = false, tall = false),
                    GalleryItem("Dasara procession", "Mysuru", video = false, tall = true)
                )
            ),
            Troupe(
                name = "Nandi Janapada Kala Tanda",
                artType = "Pooja Kunitha",
                district = "Tumakuru",
                leadName = "Savitha N",
                phone = "9876501234",
                serviceArea = "Tumakuru, Bengaluru Rural, Chikkaballapura",
                description = "Devotional folk troupe with coordinated costumes and strong festival performance experience.",
                memberCount = "8",
                rating = "4.6",
                responseTime = "Usually replies within 1 hour",
                bookingNote = "A compact troupe for devotional openings, village fairs, and family functions.",
                equipment = listOf("Pooja props", "Costumes", "Portable speakers", "Lead singer"),
                eventTypes = listOf("Festival", "Temple", "Community"),
                galleryItems = listOf(
                    GalleryItem("Village temple program", "Tumakuru", video = false, tall = true),
                    GalleryItem("Festival stage video", "Chikkaballapura", video = true, tall = false),
                    GalleryItem("Community hall event", "Bengaluru Rural", video = false, tall = false)
                )
            ),
            Troupe(
                name = "Chamundi Veeragase Kala Balaga",
                artType = "Veeragase",
                district = "Mysuru",
                leadName = "Mahadeva Swamy",
                phone = "9988776655",
                serviceArea = "Mysuru, Kodagu, Chamarajanagar, Mandya",
                description = "High-energy Veeragase artists suited for processions, cultural festivals, and public celebrations.",
                memberCount = "15",
                rating = "4.9",
                responseTime = "Usually replies in 15 minutes",
                bookingNote = "Ideal when the planner wants a dramatic, high-energy procession or stage opening.",
                equipment = listOf("Full costumes", "Traditional instruments", "Stage props", "Event anchor"),
                eventTypes = listOf("Procession", "Festival", "Public event"),
                galleryItems = listOf(
                    GalleryItem("Dasara procession", "Mysuru", video = false, tall = true),
                    GalleryItem("Public event video", "Mandya", video = true, tall = false),
                    GalleryItem("Open-air stage", "Chamarajanagar", video = false, tall = false)
                )
            ),
            Troupe(
                name = "Gorava Shiva Kala Sangha",
                artType = "Goravara Kunitha",
                district = "Haveri",
                leadName = "Basavaraj K",
                phone = "9123456789",
                serviceArea = "Haveri, Dharwad, Gadag, Davanagere",
                description = "Authentic Goravara Kunitha troupe for temple functions and cultural showcases.",
                memberCount = "10",
                rating = "4.7",
                responseTime = "Usually replies within 45 minutes",
                bookingNote = "Strong choice for temple rituals, cultural showcases, and documentary-style events.",
                equipment = listOf("Damaru set", "Traditional costumes", "Face paint kit", "Travel vehicle"),
                eventTypes = listOf("Temple", "Cultural show", "Rural festival"),
                galleryItems = listOf(
                    GalleryItem("Temple courtyard", "Haveri", video = false, tall = true),
                    GalleryItem("Rural festival video", "Gadag", video = true, tall = false),
                    GalleryItem("Cultural showcase", "Dharwad", video = false, tall = false)
                )
            ),
            Troupe(
                name = "Karavali Yakshagana Mela",
                artType = "Yakshagana",
                district = "Dakshina Kannada",
                leadName = "Vishwanath Bhat",
                phone = "9090909090",
                serviceArea = "Dakshina Kannada, Udupi, Uttara Kannada, Bengaluru",
                description = "Yakshagana team with costumes, makeup support, and short-format event performances.",
                memberCount = "18",
                rating = "4.8",
                responseTime = "Usually replies in 30 minutes",
                bookingNote = "Offers short-format Yakshagana for schools, cultural nights, and city events.",
                equipment = listOf("Costume trunks", "Makeup kit", "Chende", "Maddale"),
                eventTypes = listOf("School", "Cultural night", "Corporate"),
                galleryItems = listOf(
                    GalleryItem("Night stage performance", "Dakshina Kannada", video = false, tall = true),
                    GalleryItem("Character entry video", "Udupi", video = true, tall = false),
                    GalleryItem("School cultural event", "Bengaluru", video = false, tall = false)
                )
            )
        )
    }
}
