package com.example.realitycheck

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity : AppCompatActivity() {

    private var index = 0
    private var score = 0

    private lateinit var txtQuestion: TextView
    private lateinit var txtProgress: TextView
    private lateinit var txtFeedback: TextView
    private lateinit var btnHack: Button
    private lateinit var btnMyth: Button
    private lateinit var btnNext: Button

    private val questions = arrayOf(
        "Putting your phone in rice fixes water damage.",
        "Baking soda removes fridge odours.",
        "Touching a toad gives you warts.",
        "Cold showers improve circulation.",
        "Cracking your knuckles causes arthritis."
    )

    private val answers = arrayOf(
        false,
        true,
        false,
        true,
        false
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_question)

        // Link UI components
        txtQuestion = findViewById(R.id.txtQuestion)
        txtProgress = findViewById(R.id.txtProgress)
        txtFeedback = findViewById(R.id.txtFeedback)
        btnHack = findViewById(R.id.btnHack)
        btnMyth = findViewById(R.id.btnMyth)
        btnNext = findViewById(R.id.btnNext)

        loadQuestion()

        btnHack.setOnClickListener {
            checkAnswer(true)
        }

        btnMyth.setOnClickListener {
            checkAnswer(false)
        }

        btnNext.setOnClickListener {
            index++

            if (index < questions.size) {
                loadQuestion()
                txtFeedback.text = ""
                btnNext.visibility = View.INVISIBLE

                // Re-enable buttons for next question
                btnHack.isEnabled = true
                btnMyth.isEnabled = true

            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                startActivity(intent)

                // Smooth transition
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)

                finish()
            }
        }
    }

    private fun loadQuestion() {
        txtQuestion.text = questions[index]
        txtProgress.text = "Progress: ${index + 1}/${questions.size}"
    }

    private fun checkAnswer(userAnswer: Boolean) {

        // Disable buttons after answer (prevents spam clicking)
        btnHack.isEnabled = false
        btnMyth.isEnabled = false

        if (userAnswer == answers[index]) {
            score++
            txtFeedback.text = "✅ Correct! That’s a real hack."
        } else {
            txtFeedback.text = "❌ Wrong! That’s an urban myth."
        }

        btnNext.visibility = View.VISIBLE
    }
}