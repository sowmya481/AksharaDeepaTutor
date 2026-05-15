package com.example.project

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSubjects = findViewById<Button>(R.id.btnSubjects)
        val btnQuiz = findViewById<Button>(R.id.btnQuiz)
        val btnProgress = findViewById<Button>(R.id.btnProgress)

        btnSubjects.setOnClickListener {
            startActivity(Intent(this, SubjectActivity::class.java))
        }

        btnQuiz.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }
        btnProgress.setOnClickListener {
            startActivity(Intent(this, ProgressActivity::class.java))
        }
    }
}