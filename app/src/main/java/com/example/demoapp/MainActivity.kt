package com.example.demoapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.home)
        val linear = findViewById<Button>(R.id.linearlayout)
        val relative = findViewById<Button>(R.id.relativelayout)
        val constraint = findViewById<Button>(R.id.constraintlayout)
        linear.setOnClickListener {
            startActivity(Intent(this, LinearActivity::class.java))
        }
        relative.setOnClickListener {
            startActivity(Intent(this, RelativeActivity::class.java))
        }
        constraint.setOnClickListener {
            startActivity(Intent(this, ConstraintActivity::class.java))
        }





    }



}