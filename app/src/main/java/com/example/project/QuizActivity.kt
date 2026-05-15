package com.example.project

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    data class Question(
        val question: String,
        val options: List<String>,
        val answer: Int,
        val subject: String
    )

    private lateinit var questions: List<Question>

    private var index = 0
    private var score = 0

    private lateinit var tvQuestion: TextView
    private lateinit var tvScore: TextView
    private lateinit var tvTimer: TextView

    private lateinit var radioGroup: RadioGroup
    private lateinit var opt1: RadioButton
    private lateinit var opt2: RadioButton
    private lateinit var opt3: RadioButton
    private lateinit var opt4: RadioButton

    private lateinit var btnNext: Button

    private var timer: CountDownTimer? = null

    // REVIEW ANSWERS
    private val reviewAnswers = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvQuestion = findViewById(R.id.tvQuestion)
        tvScore = findViewById(R.id.tvScore)
        tvTimer = findViewById(R.id.tvTimer)

        radioGroup = findViewById(R.id.radioGroup)

        opt1 = findViewById(R.id.opt1)
        opt2 = findViewById(R.id.opt2)
        opt3 = findViewById(R.id.opt3)
        opt4 = findViewById(R.id.opt4)

        btnNext = findViewById(R.id.btnNext)

        val subject = intent.getStringExtra("subject") ?: "math"

        val allQuestions = listOf(

            // MATH
            Question("2+2?", listOf("2", "3", "4", "5"), 2, "math"),
            Question("5*3?", listOf("10", "15", "20", "25"), 1, "math"),
            Question("10/2?", listOf("2", "3", "5", "6"), 2, "math"),
            Question("Square root of 16?", listOf("2", "4", "6", "8"), 1, "math"),
            Question("7+8?", listOf("10", "12", "15", "20"), 2, "math"),

            // SCIENCE
            Question("Sun rises in?", listOf("West", "East", "North", "South"), 1, "science"),
            Question("Water formula?", listOf("H2O", "CO2", "O2", "NaCl"), 0, "science"),
            Question(
                "Gas we breathe?",
                listOf("Oxygen", "Nitrogen", "CO2", "Helium"),
                0,
                "science"
            ),
            Question("Largest planet?", listOf("Earth", "Mars", "Jupiter", "Moon"), 2, "science"),
            Question("Human heart chambers?", listOf("2", "3", "4", "5"), 2, "science"),

            // SOCIAL
            Question(
                "Capital of India?",
                listOf("Delhi", "Mumbai", "Chennai", "Kolkata"),
                0,
                "social"
            ),
            Question("State of Mysore?", listOf("KA", "TN", "AP", "KL"), 0, "social"),
            Question("PM of India?", listOf("Modi", "Rahul", "President", "CM"), 0, "social"),
            Question("National animal?", listOf("Tiger", "Lion", "Elephant", "Dog"), 0, "social"),
            Question("Indian flag colors?", listOf("2", "3", "4", "5"), 1, "social")
        )

        questions = allQuestions.filter { it.subject == subject }.take(5)

        loadQuestion()
        startTimer()

        btnNext.setOnClickListener {

            checkAnswer()

            index++

            if (index < questions.size) {

                loadQuestion()

                radioGroup.clearCheck()

                startTimer()

            } else {

                saveScore(subject)

                showResult()
            }
        }
    }

    private fun loadQuestion() {

        val q = questions[index]

        tvQuestion.text = q.question

        opt1.text = q.options[0]
        opt2.text = q.options[1]
        opt3.text = q.options[2]
        opt4.text = q.options[3]

        tvScore.text = "Score: $score"
    }

    private fun checkAnswer() {

        val selectedId = radioGroup.checkedRadioButtonId

        if (selectedId == -1) {
            reviewAnswers.add("Question ${index + 1}: Not Answered")
            return
        }

        val answerIndex = when (selectedId) {
            R.id.opt1 -> 0
            R.id.opt2 -> 1
            R.id.opt3 -> 2
            R.id.opt4 -> 3
            else -> -1
        }

        if (answerIndex == questions[index].answer) {

            score++

            reviewAnswers.add("Question ${index + 1}: Correct")

        } else {

            reviewAnswers.add("Question ${index + 1}: Wrong")
        }
    }

    private fun startTimer() {

        timer?.cancel()

        timer = object : CountDownTimer(30000, 1000) {

            override fun onTick(millisUntilFinished: Long) {

                tvTimer.text = "Time: ${millisUntilFinished / 1000}"
            }

            override fun onFinish() {

                Toast.makeText(this@QuizActivity, "Time Up!", Toast.LENGTH_SHORT).show()

                btnNext.performClick()
            }

        }.start()
    }

    private fun saveScore(subject: String) {

        val prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE)

        when (subject) {

            "math" ->
                prefs.edit().putInt("math_score", score).apply()

            "science" ->
                prefs.edit().putInt("science_score", score).apply()

            "social" ->
                prefs.edit().putInt("social_score", score).apply()
        }
    }

    private fun showResult() {

        val intent = Intent(this, ResultActivity::class.java)

        intent.putExtra("score", score)
        intent.putExtra("total", questions.size)

        startActivity(intent)

        finish()
    }
}