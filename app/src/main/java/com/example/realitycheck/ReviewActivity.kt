package com.example.realitycheck

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ReviewActivity : AppCompatActivity() {

    private val questions = arrayOf(
        "Putting your phone in rice fixes water damage.",
        "Baking soda removes fridge odours.",
        "Touching a toad gives you warts.",
        "Cold showers improve circulation.",
        "Cracking your knuckles causes arthritis."
    )

    private val answers = arrayOf(
        "Urban Myth",
        "Hack",
        "Urban Myth",
        "Hack",
        "Urban Myth"
    )

    private val explanations = arrayOf(
        "Rice is not reliable for removing moisture from inside a phone.",
        "Baking soda can absorb smells and help keep a fridge fresh.",
        "Warts are caused by viruses, not by touching toads.",
        "Cold showers may support circulation by improving blood flow.",
        "Cracking knuckles has not been proven to directly cause arthritis."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        val txtReview = findViewById<TextView>(R.id.txtReview)
        val btnBackHome = findViewById<Button>(R.id.btnBackHome)

        val reviewText = StringBuilder()

        for (i in questions.indices) {
            reviewText.append("🔹 Question ${i + 1}\n")
            reviewText.append("${questions[i]}\n\n")

            reviewText.append("✔ Correct Answer: ${answers[i]}\n")
            reviewText.append("💡 Explanation: ${explanations[i]}\n\n")

            reviewText.append("━━━━━━━━━━━━━━━━━━━━━━\n\n")
        }

        txtReview.text = reviewText.toString()

        btnBackHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Smooth transition
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)

            finish()
        }
    }
}