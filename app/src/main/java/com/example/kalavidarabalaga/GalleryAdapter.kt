package com.example.kalavidarabalaga

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GalleryAdapter(
    private val listener: (GalleryItem) -> Unit
) : RecyclerView.Adapter<GalleryAdapter.GalleryViewHolder>() {
    private val items = mutableListOf<GalleryItem>()

    fun submitList(updatedItems: List<GalleryItem>) {
        items.clear()
        items.addAll(updatedItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GalleryViewHolder {
        val context = parent.context
        val card = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(Color.WHITE, dp(context, 8), Color.rgb(221, 194, 133))
            layoutParams = RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(dp(context, 6), dp(context, 6), dp(context, 6), dp(context, 6))
            }
        }

        val image = FrameLayout(context).apply {
            background = gradient(RED, BLUE, dp(context, 8))
        }

        val play = TextView(context).apply {
            text = "PLAY"
            setTextColor(Color.WHITE)
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        image.addView(
            play,
            FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )

        val caption = TextView(context).apply {
            setTextColor(MUTED)
            textSize = 12f
            typeface = Typeface.DEFAULT_BOLD
            setPadding(dp(context, 8), dp(context, 7), dp(context, 8), dp(context, 8))
        }

        card.addView(image)
        card.addView(caption)
        return GalleryViewHolder(card, image, play, caption)
    }

    override fun onBindViewHolder(holder: GalleryViewHolder, position: Int) {
        val item = items[position]
        holder.caption.text = "${if (item.video) "Video" else "Photo"} - ${item.caption}\n${item.venue}"
        holder.play.visibility = if (item.video) View.VISIBLE else View.GONE
        val imageHeight = if (item.tall) dp(holder.itemView.context, 178) else dp(holder.itemView.context, 126)
        holder.image.layoutParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            imageHeight
        )
        holder.image.background = gradient(
            if (item.video) BLUE else GREEN,
            RED,
            dp(holder.itemView.context, 8)
        )
        holder.itemView.setOnClickListener { listener(item) }
    }

    override fun getItemCount(): Int = items.size

    class GalleryViewHolder(
        itemView: View,
        val image: FrameLayout,
        val play: TextView,
        val caption: TextView
    ) : RecyclerView.ViewHolder(itemView)

    companion object {
        private val RED = Color.rgb(158, 27, 50)
        private val BLUE = Color.rgb(30, 78, 140)
        private val GREEN = Color.rgb(46, 125, 50)
        private val MUTED = Color.rgb(98, 90, 84)

        private fun rounded(color: Int, radius: Int, strokeColor: Int): GradientDrawable =
            GradientDrawable().apply {
                setColor(color)
                cornerRadius = radius.toFloat()
                setStroke(1, strokeColor)
            }

        private fun gradient(start: Int, end: Int, radius: Int): GradientDrawable =
            GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(start, end)).apply {
                cornerRadius = radius.toFloat()
            }

        private fun dp(context: Context, value: Int): Int =
            (value * context.resources.displayMetrics.density).toInt()
    }
}
