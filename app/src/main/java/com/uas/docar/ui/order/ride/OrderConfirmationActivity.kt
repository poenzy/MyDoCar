package com.uas.docar.ui.order.ride

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.uas.docar.databinding.ActivityOrderConfirmationBinding
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.CameraUpdateFactory
import android.widget.Toast

class OrderConfirmationActivity : AppCompatActivity(), OnMapReadyCallback { // WAJIB IMPLEMENTASI

    private lateinit var binding: ActivityOrderConfirmationBinding
    private lateinit var googleMap: GoogleMap

    // Data Dummy Statis Harga
    private val HARGA_MOTOR = 7500
    private val HARGA_MOBIL = 60500

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Map Fragment
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map_container) as SupportMapFragment // ID dari layout XML
        mapFragment.getMapAsync(this) // Panggil onMapReady setelah peta siap

        // 2. Tampilkan Harga Awal (Default Motor)
        updatePriceDisplay(HARGA_MOTOR)

        // 3. Listener untuk RadioGroup Kendaraan
        binding.rgKendaraan.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                binding.rbMotor.id -> updatePriceDisplay(HARGA_MOTOR)
                binding.rbMobil.id -> updatePriceDisplay(HARGA_MOBIL)
            }
        }

        // 4. Listener Tombol Mencari Driver
        binding.btnCariDriver.setOnClickListener {
            // Simulasi pindah ke layar status driver
            val intent = Intent(this, DriverStatusActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * Dipanggil ketika GoogleMap siap digunakan.
     */
    override fun onMapReady(gMap: GoogleMap) {
        googleMap = gMap
        Toast.makeText(this, "Peta sudah dimuat!", Toast.LENGTH_SHORT).show()

        // SIMULASI: Tambahkan marker rute dummy
        val origin = LatLng(-7.6329, 111.5265) // Contoh Lokasi Asal (Madiun)
        val destination = LatLng(-7.6450, 111.5300) // Contoh Lokasi Tujuan

        // Tambahkan marker
        googleMap.addMarker(MarkerOptions().position(origin).title("Lokasi Asal"))
        googleMap.addMarker(MarkerOptions().position(destination).title("Lokasi Tujuan"))

        // Gerakkan kamera ke lokasi asal
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(origin, 14f))
    }

    private fun updatePriceDisplay(price: Int) {
        val formattedPrice = String.format("Rp. %,d,-", price)
        binding.tvBasePrice.text = formattedPrice
        // Asumsi tvBasePrice digunakan untuk menampilkan harga di layout ini
    }
}