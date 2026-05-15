package com.example.project

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_result)

        val tvFinalScore = findViewById<TextView>(R.id.tvFinalScore)
        val tvReview = findViewById<TextView>(R.id.tvReview)
        val btnProgress = findViewById<Button>(R.id.btnProgress)

        val score = intent.getIntExtra("score", 0)
        val total = intent.getIntExtra("total", 0)

        tvFinalScore.text = "Your Score: $score / $total"

        tvReview.text = """

""".trimIndent()

        btnProgress.setOnClickListener {
            startActivity(Intent(this, ProgressActivity::class.java))
        }
    }
}