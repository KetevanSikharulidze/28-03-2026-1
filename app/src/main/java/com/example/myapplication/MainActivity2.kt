package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.myapplication.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {

    lateinit var binding: ActivityMain2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        init()
    }

    private fun init() = with(binding){

        val name = intent.extras?.getString("NAME","")
        val age = intent.getIntExtra("AGE",0)

        nextButton2.setOnClickListener {
            val intent = Intent(this@MainActivity2,MainActivity3::class.java)

            val checkbox = checkBox.isChecked
            val switch = switch1.isChecked

            // ველებიც გადავაგზავნეთ
            intent.putExtra("NAME",name)
            intent.putExtra("AGE",age)

            //ახლებიც
            intent.putExtra("CHECK",checkbox)
            intent.putExtra("SWITCH",switch)

            startActivity(intent)
            finish() // სტეკიდან ამოგდება
        }
    }

}