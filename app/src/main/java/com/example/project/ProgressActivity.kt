package com.example.project

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProgressActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_progress)

        val tv = findViewById<TextView>(R.id.tvProgress)

        val prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE)

        val math = prefs.getInt("math_score", 0)
        val science = prefs.getInt("science_score", 0)
        val social = prefs.getInt("social_score", 0)

        // convert score to percentage (out of 5 questions)
        val mathPercent = (math * 100) / 5
        val sciencePercent = (science * 100) / 5
        val socialPercent = (social * 100) / 5

        tv.text = """
            Math: $mathPercent%
            Science: $sciencePercent%
            Social: $socialPercent%
        """.trimIndent()
    }
}