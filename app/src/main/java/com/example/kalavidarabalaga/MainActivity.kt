package com.example.kalavidarabalaga

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity(), TroupeAdapter.Listener {

    private val troupes = mutableListOf<Troupe>()
    private val artistRepository: ArtistRepository = LocalArtistRepository()

    private var troupeAdapter: TroupeAdapter? = null
    private var searchInput: EditText? = null
    private var emptyState: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(158, 27, 50)

        showHomeScreen()
        loadData()
    }

    private fun loadData() {
        artistRepository.loadTroupes {
            runOnUiThread {
                troupes.clear()
                troupes.addAll(it)
                applyFilters()
            }
        }
    }

    private fun showHomeScreen() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
        }

        // Title
        val title = TextView(this).apply {
            text = "Kalavidara Balaga"
            textSize = 20f
            setPadding(20, 20, 20, 10)
            setTextColor(Color.BLACK)
        }

        root.addView(title)

        // Search Box
        searchInput = EditText(this).apply {
            hint = "Search troupe..."
            setPadding(20, 10, 20, 10)
        }

        root.addView(searchInput)

        val recyclerView = RecyclerView(this)
        troupeAdapter = TroupeAdapter(this)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = troupeAdapter

        root.addView(
            recyclerView,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        // Empty State
        emptyState = TextView(this).apply {
            text = "No data found"
            gravity = Gravity.CENTER
            textSize = 16f
            visibility = View.GONE
        }

        root.addView(emptyState)

        setContentView(root)

        // Search listener
        searchInput?.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = applyFilters()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun applyFilters() {
        val adapter = troupeAdapter ?: return

        val filtered = troupes.filter {
            it.name.contains(searchInput?.text.toString(), true)
        }

        adapter.submitList(ArrayList(filtered))

        if (filtered.isEmpty()) {
            emptyState?.visibility = View.VISIBLE
        } else {
            emptyState?.visibility = View.GONE
        }
    }

    override fun onTroupeSelected(troupe: Troupe) {
        Toast.makeText(this, troupe.name, Toast.LENGTH_SHORT).show()
    }

    override fun onCallTroupe(troupe: Troupe) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = Uri.parse("tel:${troupe.phone}")
        startActivity(intent)
    }
}