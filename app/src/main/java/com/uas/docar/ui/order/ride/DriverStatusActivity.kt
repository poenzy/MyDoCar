package com.uas.docar.ui.order.ride

import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.LinearInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.uas.docar.databinding.ActivityDriverStatusBinding
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class DriverStatusActivity : AppCompatActivity(), OnMapReadyCallback { // WAJIB IMPLEMENTASI

    private lateinit var binding: ActivityDriverStatusBinding
    private lateinit var googleMap: GoogleMap

    // Waktu simulasi sebelum trip dianggap selesai (5 detik)
    private val TRIP_SIMULATION_TIME: Long = 5000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDriverStatusBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Map Fragment
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map_container_status) as SupportMapFragment // ID dari layout XML
        mapFragment.getMapAsync(this)

        // 2. Mulai animasi Progress Bar
        startProgressAnimation()

        // 3. Mulai Timer untuk Simulasi Trip Selesai
        Handler(Looper.getMainLooper()).postDelayed({
            navigateToTripFinished()
        }, TRIP_SIMULATION_TIME)
    }

    /**
     * Dipanggil ketika GoogleMap siap digunakan.
     */
    override fun onMapReady(gMap: GoogleMap) {
        googleMap = gMap

        // SIMULASI: Tambahkan marker Driver dan Tujuan
        val driverLocation = LatLng(-7.6320, 111.5200)
        val destination = LatLng(-7.6450, 111.5300)

        googleMap.addMarker(MarkerOptions().position(driverLocation).title("Driver"))
        googleMap.addMarker(MarkerOptions().position(destination).title("Tujuan"))

        // Fokus kamera di antara driver dan tujuan
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(driverLocation, 13f))
    }

    /**
     * Membuat animasi Progress Bar dari 0% ke 100% dalam 5 detik.
     */
    private fun startProgressAnimation() {
        val animator = ObjectAnimator.ofInt(
            binding.driverProgress,
            "progress",
            0,
            100
        )

        animator.duration = TRIP_SIMULATION_TIME
        animator.interpolator = LinearInterpolator()
        animator.start()
    }

    private fun navigateToTripFinished() {
        val intent = Intent(this, OrderFinishedActivity::class.java)
        startActivity(intent)
        finish()
    }
}