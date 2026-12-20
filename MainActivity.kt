package com.aihero.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private var remaining = 10
    private lateinit var quota: TextView
    private lateinit var prompt: EditText
    private var selectedImage = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(12, 16, 30))
        }
        fun text(value: String, size: Float, color: Int = Color.WHITE): TextView =
            TextView(this).apply { text = value; textSize = size; setTextColor(color) }

        page.addView(text("AI HERO", 32f).apply { gravity = Gravity.CENTER; setTypeface(null, 1) })
        page.addView(text("Turn your ideas into videos", 16f, Color.LTGRAY).apply {
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 20)
        })
        quota = text("Free videos remaining: $remaining / 10", 14f, Color.rgb(120, 220, 170))
        page.addView(quota)
        page.addView(text("Describe your video", 16f).apply { setPadding(0, 24, 0, 8) })
        prompt = EditText(this).apply {
            hint = "Example: A cinematic sunrise over the mountains..."
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            minLines = 4
            gravity = Gravity.TOP
            setPadding(14, 12, 14, 12)
            setBackgroundColor(Color.rgb(35, 42, 60))
        }
        page.addView(prompt, LinearLayout.LayoutParams(-1, 130))
        page.addView(text("Choose a style", 16f).apply { setPadding(0, 20, 0, 8) })
        val styles = Spinner(this)
        val styleNames = listOf("Cinematic", "Realistic", "Anime", "3D Animation", "Cartoon", "Fantasy", "Documentary", "Artistic")
        styles.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, styleNames)
        page.addView(styles)
        val imageButton = Button(this).apply {
            text = "SELECT IMAGE (OPTIONAL)"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_GET_CONTENT).apply { type = "image/*" }
                startActivityForResult(intent, 100)
            }
        }
        page.addView(imageButton)
        val create = Button(this).apply {
            text = "CREATE VIDEO"
            setOnClickListener {
                if (prompt.text.toString().trim().isEmpty()) {
                    Toast.makeText(this@MainActivity, "Please describe your video first.", Toast.LENGTH_SHORT).show()
                } else if (remaining <= 0) {
                    Toast.makeText(this@MainActivity, "Your 10 free demo credits are used.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@MainActivity,
                        "Prototype ready. Connect a video-generation API to render videos.", Toast.LENGTH_LONG).show()
                }
            }
        }
        page.addView(create)
        page.addView(text(
            "Prototype note: video rendering is not connected yet. A secure backend and an AI video provider API are required. The 10-video counter is a demo UI only.",
            12f, Color.LTGRAY
        ).apply { setPadding(0, 18, 0, 0) })
        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }
}
