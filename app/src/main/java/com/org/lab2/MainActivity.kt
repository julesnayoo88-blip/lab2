package com.org.lab2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    /*
    * val resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data: Intent? = reseck that we have data returned
            val question = data.getStringExtra("question_key") // 'string1' needs to match the key we used when we put the string in the Intent
            val answer = data.getStringExtra("answer_key")
ult.data
        if (data != null) { // Ch
            // Log the value of the strings for easier debugging
            Log.i("MainActivity", "question: $question")
            Log.i("MainActivity", "answer: $answer")

            findViewById<TextView>(R.id.flashcard_question).text = question
            findViewById<TextView>(R.id.flashcard_answer).text = answer
        } else {
            Log.i("MainActivity", "Returned null data from AddCardActivity")
        }
    }*/



    val resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data: Intent? = result.data
        if (data != null) { // Check that we have data returned
            val question = data.getStringExtra("question_key") // 'string1' needs to match the key we used when we put the string in the Intent
            val answer = data.getStringExtra("answer_key")

            // Log the value of the strings for easier debugging
            Log.i("MainActivity", "question: $question")
            Log.i("MainActivity", "answer: $answer")

            findViewById<TextView>(R.id.flashcard_question).text=question
            findViewById<TextView>(R.id.flashcard_answer).text=answer
        } else {
            Log.i("MainActivity", "Returned null data from AddCardActivity")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val questionText = findViewById<TextView>(R.id.flashcard_question)
        val answerText = findViewById<TextView>(R.id.flashcard_answer)
        val icon = findViewById<ImageView>(R.id.add_button)

        icon.setOnClickListener {
            val intent = Intent(this, AddCardActivity::class.java)
            resultLauncher.launch(intent)
        }

        questionText.setOnClickListener {
            questionText.visibility = View.INVISIBLE
            answerText.visibility = View.VISIBLE
        }

        answerText.setOnClickListener {
            questionText.visibility = View.VISIBLE
            answerText.visibility = View.INVISIBLE
        }

/*
* icon.setOnClickListener {
            val intent = Intent(this, AddCardActivity::class.java)
            resultLauncher.launch(intent)
        }

        questionText.setOnClickListener {
            questionText.visibility = View.INVISIBLE
            answerText.visibility = View.VISIBLE
        }

        answerText.setOnClickListener {
            questionText.visibility = View.VISIBLE
            answerText.visibility = View.INVISIBLE
        }*/


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}