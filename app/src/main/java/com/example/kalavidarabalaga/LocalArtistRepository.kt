package com.example.kalavidarabalaga

import android.os.Handler
import android.os.Looper

class LocalArtistRepository : ArtistRepository {

    override fun loadTroupes(callback: (List<Troupe>) -> Unit) {
        Handler(Looper.getMainLooper()).postDelayed({
            callback(Troupe.sampleData())
        }, 500)
    }
}