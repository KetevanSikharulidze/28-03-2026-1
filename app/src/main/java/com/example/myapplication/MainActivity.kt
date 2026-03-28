package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

//    private lateinit var nameET : String

    lateinit var binding : ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {

            nextButton1.setOnClickListener {
                val name = nameEditText.text.toString()
                val age = ageEditText.text.toString()

                if (!age.isNullOrEmpty()) {
                    age.toInt()
                }

                val intent = Intent(this@MainActivity, MainActivity2::class.java)

                intent.putExtra("NAME",name)
                intent.putExtra("AGE",age)

                startActivity(intent)
                finish() // სტეკიდან ამოგდება
            }

        }



//        setContentView(R.layout.activity_main)
//        nameET = findViewById<EditText>(R.id.name_edit_text)

    }
}