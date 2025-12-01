package com.org.lab2

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddCardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
           super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_card)

        val questionField = findViewById<EditText>(R.id.add_question)
        val answerField = findViewById<EditText>(R.id.add_response)
        val saveBtn = findViewById<ImageView>(R.id.save_button)
        val cancelBtn = findViewById<ImageView>(R.id.cancel_button)

        cancelBtn.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }

        saveBtn.setOnClickListener {
            val userQuestion = questionField.text.toString()
            val userAnswer = answerField.text.toString()

            val data = Intent() // create a new Intent, this is where we will put our data

            data.putExtra(
                "question_key",
                userQuestion
            ) // puts one string into the Intent, with the key as 'string1'

            data.putExtra(
                "answer_key",
                userAnswer
            ) // puts another string into the Intent, with the key as 'string2

            setResult(RESULT_OK, data) // set result code and bundle data for response

            finish()

        }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}


/*
* saveButton.setOnClickListener {
            val question = questionField.text.toString()
            val answer = answerField.text.toString()
            val data = Intent().apply {
                putExtra("question_key", question)
                putExtra("answer_key", answer)
            }
            setResult(RESULT_OK, data)
            finish()
        }*/