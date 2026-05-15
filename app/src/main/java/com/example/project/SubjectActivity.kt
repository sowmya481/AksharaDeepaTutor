package com.example.project

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SubjectActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_subject)

        val prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE)

        // CHECKBOXES
        val math1 = findViewById<CheckBox>(R.id.math1)
        val math2 = findViewById<CheckBox>(R.id.math2)

        val science1 = findViewById<CheckBox>(R.id.science1)
        val science2 = findViewById<CheckBox>(R.id.science2)

        val social1 = findViewById<CheckBox>(R.id.social1)
        val social2 = findViewById<CheckBox>(R.id.social2)

        // TEXTVIEWS
        val tvMath = findViewById<TextView>(R.id.tvMathProgress)
        val tvScience = findViewById<TextView>(R.id.tvScienceProgress)
        val tvSocial = findViewById<TextView>(R.id.tvSocialProgress)
        val tvGoal = findViewById<TextView>(R.id.tvGoal)

        // PROGRESS BARS
        val mathBar = findViewById<ProgressBar>(R.id.mathProgressBar)
        val scienceBar = findViewById<ProgressBar>(R.id.scienceProgressBar)
        val socialBar = findViewById<ProgressBar>(R.id.socialProgressBar)

        // LOAD SAVED VALUES
        math1.isChecked = prefs.getBoolean("math1", false)
        math2.isChecked = prefs.getBoolean("math2", false)

        science1.isChecked = prefs.getBoolean("science1", false)
        science2.isChecked = prefs.getBoolean("science2", false)

        social1.isChecked = prefs.getBoolean("social1", false)
        social2.isChecked = prefs.getBoolean("social2", false)

        // UPDATE FUNCTION
        fun updateProgress() {

            val mathDone =
                (if (math1.isChecked) 1 else 0) +
                        (if (math2.isChecked) 1 else 0)

            val scienceDone =
                (if (science1.isChecked) 1 else 0) +
                        (if (science2.isChecked) 1 else 0)

            val socialDone =
                (if (social1.isChecked) 1 else 0) +
                        (if (social2.isChecked) 1 else 0)

            val mathPercent = (mathDone * 100) / 2
            val sciencePercent = (scienceDone * 100) / 2
            val socialPercent = (socialDone * 100) / 2

            // TEXT
            tvMath.text = "Math Progress: $mathPercent%"
            tvScience.text = "Science Progress: $sciencePercent%"
            tvSocial.text = "Social Progress: $socialPercent%"

            // PROGRESS BAR
            mathBar.progress = mathPercent
            scienceBar.progress = sciencePercent
            socialBar.progress = socialPercent

            // DAILY GOAL
            val totalDone = mathDone + scienceDone + socialDone

            if (totalDone > 0) {
                tvGoal.text = "✅ Daily Goal Completed!"
            } else {
                tvGoal.text = "⚠ Complete 1 Chapter Today"
            }
        }

        // SAVE FUNCTION
        fun save(key: String, value: Boolean) {
            prefs.edit().putBoolean(key, value).apply()
        }

        // CHECKBOX LISTENERS
        math1.setOnCheckedChangeListener { _, b -> save("math1", b); updateProgress() }
        math2.setOnCheckedChangeListener { _, b -> save("math2", b); updateProgress() }

        science1.setOnCheckedChangeListener { _, b -> save("science1", b); updateProgress() }
        science2.setOnCheckedChangeListener { _, b -> save("science2", b); updateProgress() }

        social1.setOnCheckedChangeListener { _, b -> save("social1", b); updateProgress() }
        social2.setOnCheckedChangeListener { _, b -> save("social2", b); updateProgress() }

        // QUIZ BUTTONS
        findViewById<Button>(R.id.btnMathQuiz).setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("subject", "math")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnScienceQuiz).setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("subject", "science")
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnSocialQuiz).setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("subject", "social")
            startActivity(intent)
        }

        updateProgress()
    }
}