package com.example.loginactivity.ui.login

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.loginactivity.R
import com.example.loginactivity.databinding.ActivityLoginBinding
import com.example.loginactivity.repository.AuthRepository
import com.example.loginactivity.ui.welcome.WelcomeActivity
import com.google.android.material.snackbar.Snackbar


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels {
        LoginViewModelFactory(AuthRepository())
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val username = binding.username.text.toString()
            val password = binding.password.text.toString()

            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(binding.root.windowToken, 0)

            viewModel.login(username, password)
        }

        viewModel.loginResult.observe(this) { result ->
            result.onSuccess { user ->
                val intent = Intent(this, WelcomeActivity::class.java)
                intent.putExtra("username", user.username)
                startActivity(intent)
                finish()
            }
            result.onFailure { e ->
                Snackbar.make(binding.root, e.message ?: getString(R.string.login_failed), Snackbar.LENGTH_LONG).show()
            }
        }
    }
}