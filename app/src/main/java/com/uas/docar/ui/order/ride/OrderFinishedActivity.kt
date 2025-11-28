package com.uas.docar.ui.order.ride

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.uas.docar.databinding.ActivityOrderFinishedBinding
import com.uas.docar.ui.home.HomeActivity // Untuk navigasi ke Beranda

class OrderFinishedActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderFinishedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderFinishedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol Ke Beranda
        binding.btnKeBeranda.setOnClickListener {
            // Kembali ke HomeActivity (menghapus stack Activity sebelumnya)
            val intent = Intent(this, HomeActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(intent)
        }

        // Tombol Beri Rating
        binding.btnBeriRating.setOnClickListener {
            // TODO: Logika untuk memunculkan dialog/fragment rating
            // Untuk sementara, kita bisa memberi Toast
            // Toast.makeText(this, "Membuka halaman rating...", Toast.LENGTH_SHORT).show()
        }
    }
}