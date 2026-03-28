package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.myapplication.databinding.ActivityMain3Binding

class MainActivity3 : AppCompatActivity() {

    lateinit var binding: ActivityMain3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMain3Binding.inflate(layoutInflater)

        setContentView(binding.root)

//        binding.nameTextView.text = intent.getStringExtra("NAME")
        binding.nameTextView.text =
            intent.extras?.getString("NAME","")

        binding.ageTextView.text =
            intent.getIntExtra("AGE",0).toString()

        binding.isHappySwitchTextView.text =
            intent.getBooleanExtra("SWITCH",false).toString()

        binding.agreeCheckBoxTextView.text =
            intent.getBooleanExtra("CHECK",false).toString()

    }
}