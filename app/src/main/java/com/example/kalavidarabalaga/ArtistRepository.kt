package com.example.kalavidarabalaga

interface ArtistRepository {
    fun loadTroupes(callback: (List<Troupe>) -> Unit)
}
