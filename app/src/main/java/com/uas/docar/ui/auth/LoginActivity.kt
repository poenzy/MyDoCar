package com.uas.docar.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.uas.docar.databinding.ActivityLoginBinding // Dipastikan bekerja setelah Sync
import com.uas.docar.ui.home.HomeActivity
import com.uas.docar.ui.auth.RegisterActivity

class LoginActivity : AppCompatActivity() {

    // 1. Deklarasi binding
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Inisialisasi binding dan set layout
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 3. Logika Tombol Masuk: Gunakan binding.btnMasuk
        binding.btnMasuk.setOnClickListener {
            handleLogin()
        }

        // 4. Logika Teks Daftar: Gunakan binding.tvDaftar
        binding.tvDaftar.setOnClickListener {
            navigateToRegister()
        }
    }

    private fun handleLogin() {
        // Akses EditText melalui binding.etUsername dan binding.etPassword
        val username = binding.etUsername.text.toString().trim() // Diperbaiki
        val password = binding.etPassword.text.toString().trim() // Diperbaiki

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Mohon isi Username dan Password.", Toast.LENGTH_SHORT).show()
            return
        }

        // Navigasi ke HomeActivity
        Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun navigateToRegister() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }
}