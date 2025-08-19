package com.example.loginactivity.ui.welcome

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.loginactivity.databinding.ActivityWelcomeBinding
import com.example.loginactivity.R

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val username = intent.getStringExtra("username")

        binding.welcome.text = getString(R.string.welcome, username)
    }
}