package com.uas.docar.ui.order.food

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.uas.docar.databinding.ActivityDetailPesananBinding
import com.uas.docar.ui.order.ride.DriverStatusFoodActivity // <-- TARGET BARU (FOOD STATUS)
import com.uas.docar.ui.order.ride.OrderFinishedActivity // Untuk konstanta tipe order
import com.uas.docar.utils.Formatter

class DetailPesananActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailPesananBinding

    // Data Dummy Biaya
    private val HARGA_DUMMY = 10500
    private val DISKON_DUMMY = 2000
    private val BIAYA_KIRIM_DUMMY = 7000
    private val TOTAL_DUMMY = HARGA_DUMMY - DISKON_DUMMY + BIAYA_KIRIM_DUMMY

    override fun onCreate(savedInstanceState: Bundle?) {
        // ... (Kode setup) ...
        // ... (Kode setupPriceDisplay, setupListeners) ...
    }

    // ... (Fungsi setupPriceDisplay dan setupListeners) ...

    private fun handleOrderConfirmation() {
        Toast.makeText(this, "Pesanan dikonfirmasi. Mencari driver...", Toast.LENGTH_SHORT).show()

        // TARGET KOREKSI: DriverStatusFoodActivity
        val intent = Intent(this, DriverStatusFoodActivity::class.java).apply {
            // 1. Kunci Wajib: Kirim Tipe Pesanan FOOD (untuk layar akhir)
            putExtra(OrderFinishedActivity.ORDER_TYPE_KEY, OrderFinishedActivity.TYPE_FOOD)

            // 2. KIRIM SEMUA DATA BIAYA UNTUK LAYAR AKHIR
            putExtra("EXTRA_HARGA", HARGA_DUMMY)
            putExtra("EXTRA_DISKON", DISKON_DUMMY)
            putExtra("EXTRA_BIAYA_KIRIM", BIAYA_KIRIM_DUMMY)
            putExtra("EXTRA_TOTAL", TOTAL_DUMMY)
        }
        startActivity(intent)
        finish()
    }
    // ... (Fungsi showPaymentMethodBottomSheet) ...
}