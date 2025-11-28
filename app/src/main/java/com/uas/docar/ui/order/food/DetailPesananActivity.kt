package com.uas.docar.ui.order.food

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.uas.docar.databinding.ActivityDetailPesananBinding // View Binding

class DetailPesananActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailPesananBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi View Binding
        binding = ActivityDetailPesananBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data ID produk yang dikirim dari HomeFragment
        val productId = intent.getIntExtra("PRODUCT_ID", -1)

        // Logika untuk menampilkan detail produk (DUMMY)
        if (productId != -1) {
            // TODO: Logika memuat detail produk dari database/API menggunakan productId
            // Untuk sementara, kita hanya menampilkan ID di log atau Toast
        }

        // --- LISTENER UNTUK GANTI METODE PEMBAYARAN ---
        binding.btnGantiMetode.setOnClickListener {
            showPaymentMethodBottomSheet()
        }

        // --- LISTENER UNTUK TOMBOL KONFIRMASI ---
        binding.btnKonfirmasi.setOnClickListener {
            // TODO: Pindah ke OrderStatusActivity setelah konfirmasi
            Toast.makeText(this, "Pesanan dikonfirmasi. Mencari driver...", Toast.LENGTH_SHORT).show()
            // Contoh navigasi ke status pengiriman (Activity ini harus dibuat di Tahap 5)
            // val intent = Intent(this, OrderStatusActivity::class.java)
            // startActivity(intent)
            finish()
        }
    }

    /**
     * Menampilkan Bottom Sheet untuk memilih metode pembayaran (E-Wallet/Tunai).
     */
    private fun showPaymentMethodBottomSheet() {
        val paymentFragment = PaymentMethodFragment()

        // Menampilkan Bottom Sheet menggunakan SupportFragmentManager
        paymentFragment.show(supportFragmentManager, PaymentMethodFragment.TAG)
    }
}