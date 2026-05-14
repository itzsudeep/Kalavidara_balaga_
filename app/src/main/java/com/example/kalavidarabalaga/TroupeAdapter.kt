package com.example.kalavidarabalaga

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TroupeAdapter(
    private val listener: Listener
) : RecyclerView.Adapter<TroupeAdapter.TroupeViewHolder>() {
    interface Listener {
        fun onTroupeSelected(troupe: Troupe)
        fun onCallTroupe(troupe: Troupe)
    }

    private val troupes = mutableListOf<Troupe>()

    fun submitList(updatedTroupes: List<Troupe>) {
        troupes.clear()
        troupes.addAll(updatedTroupes)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TroupeViewHolder {
        val context = parent.context
        val card = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(context, 10), dp(context, 10), dp(context, 10), dp(context, 10))
            background = rounded(Color.WHITE, dp(context, 8), Color.rgb(221, 194, 133))
            layoutParams = RecyclerView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(dp(context, 14), 0, dp(context, 14), dp(context, 10))
            }
        }

        val image = FrameLayout(context).apply {
            layoutParams = LinearLayout.LayoutParams(dp(context, 94), dp(context, 112))
            background = gradient(RED, BLUE, dp(context, 8))
        }

        val imageMark = TextView(context).apply {
            text = "Folk\nArt"
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }
        image.addView(
            imageMark,
            FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )

        val body = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(context, 12), 0, 0, 0)
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        val tag = chip(context, YELLOW, Color.rgb(112, 71, 0))
        val title = text(context, 16, INK, bold = true)
        val meta = text(context, 12, MUTED, bold = false)
        val response = text(context, 11, BLUE, bold = true)
        val facts = text(context, 11, GREEN, bold = true).apply {
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        val call = Button(context).apply {
            text = "Call"
            setTextColor(Color.WHITE)
            textSize = 12f
            typeface = Typeface.DEFAULT_BOLD
            minHeight = 0
            minWidth = 0
            setPadding(dp(context, 8), 0, dp(context, 8), 0)
            background = rounded(GREEN, dp(context, 8), GREEN)
        }

        val actions = LinearLayout(context).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
            addView(facts)
            addView(call, LinearLayout.LayoutParams(dp(context, 64), dp(context, 40)))
        }

        body.addView(tag)
        body.addView(title)
        body.addView(meta)
        body.addView(response)
        body.addView(actions)
        card.addView(image)
        card.addView(body)

        return TroupeViewHolder(card, tag, title, meta, response, facts, call)
    }

    override fun onBindViewHolder(holder: TroupeViewHolder, position: Int) {
        val troupe = troupes[position]
        holder.tag.text = troupe.artType
        holder.title.text = troupe.name
        holder.meta.text = "${troupe.district} district - ${troupe.serviceArea}"
        holder.response.text = troupe.responseTime
        val equipmentText = if (troupe.equipment.isNotEmpty()) {
            troupe.equipment.first()
        } else {
            "No equipment"
        }

        holder.facts.text = "${troupe.memberCount} artists | $equipmentText"
        holder.itemView.setOnClickListener { listener.onTroupeSelected(troupe) }
        holder.call.setOnClickListener { listener.onCallTroupe(troupe) }
    }

    override fun getItemCount(): Int = troupes.size

    class TroupeViewHolder(
        itemView: View,
        val tag: TextView,
        val title: TextView,
        val meta: TextView,
        val response: TextView,
        val facts: TextView,
        val call: Button
    ) : RecyclerView.ViewHolder(itemView)

    companion object {
        private val RED = Color.rgb(158, 27, 50)
        private val YELLOW = Color.rgb(244, 180, 0)
        private val GREEN = Color.rgb(46, 125, 50)
        private val BLUE = Color.rgb(30, 78, 140)
        private val INK = Color.rgb(35, 31, 32)
        private val MUTED = Color.rgb(98, 90, 84)

        private fun text(context: Context, sp: Int, color: Int, bold: Boolean): TextView =
            TextView(context).apply {
                textSize = sp.toFloat()
                setTextColor(color)
                setLineSpacing(0f, 1.08f)
                if (bold) typeface = Typeface.DEFAULT_BOLD
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, dp(context, 6), 0, dp(context, 3))
                }
            }

        private fun chip(context: Context, background: Int, textColor: Int): TextView =
            text(context, 11, textColor, bold = true).apply {
                gravity = Gravity.CENTER
                setPadding(dp(context, 8), dp(context, 4), dp(context, 8), dp(context, 4))
                this.background = rounded(
                    Color.argb(42, Color.red(background), Color.green(background), Color.blue(background)),
                    dp(context, 6),
                    Color.TRANSPARENT
                )
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }

        private fun rounded(color: Int, radius: Int, strokeColor: Int): GradientDrawable =
            GradientDrawable().apply {
                setColor(color)
                cornerRadius = radius.toFloat()
                if (strokeColor != Color.TRANSPARENT) {
                    setStroke(1, strokeColor)
                }
            }

        private fun gradient(start: Int, end: Int, radius: Int): GradientDrawable =
            GradientDrawable(GradientDrawable.Orientation.TL_BR, intArrayOf(start, end)).apply {
                cornerRadius = radius.toFloat()
            }

        private fun dp(context: Context, value: Int): Int =
            (value * context.resources.displayMetrics.density).toInt()
    }
}
