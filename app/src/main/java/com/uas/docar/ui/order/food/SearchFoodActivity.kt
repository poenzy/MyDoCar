package com.uas.docar.ui.order.food

import android.content.Intent
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.uas.docar.data.model.Product
import com.uas.docar.databinding.ActivitySearchFoodBinding // View Binding
import com.uas.docar.ui.adapter.ProductAdapter

class SearchFoodActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchFoodBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySearchFoodBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Tombol Kembali
        binding.btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed() // Kembali ke Activity sebelumnya (HomeFragment)
        }

        // Setup RecyclerView
        setupRecyclerView()

        // Setup Listener Pencarian
        setupSearchListener()
    }

    private fun setupRecyclerView() {
        // Data Dummy untuk Hasil Pencarian (Bisa diisi dari API nanti)
        val searchResults = listOf(
            Product(5, "Ayam Geprek Sai Amin", "Rp 12.000", 4.3f),
            Product(6, "Nasi Goreng Pak Budi", "Rp 15.000", 4.8f),
            Product(7, "Soto Ayam Mbak Rini", "Rp 18.000", 4.6f),
            // ... Tambahkan hasil lain ...
        )

        val adapter = ProductAdapter(searchResults) { product ->
            // Aksi klik: Pindah ke Detail Pesanan
            navigateToDetailPesanan(product.id)
        }

        binding.rvSearchResults.layoutManager = LinearLayoutManager(this)
        binding.rvSearchResults.adapter = adapter
    }

    private fun setupSearchListener() {
        // Listener saat tombol Search di keyboard ditekan
        binding.etSearchInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = binding.etSearchInput.text.toString()
                if (query.isNotEmpty()) {
                    Toast.makeText(this, "Mencari: $query", Toast.LENGTH_SHORT).show()
                    // TODO: Implementasi logika filter/panggilan API berdasarkan 'query'
                }
                true
            } else {
                false
            }
        }
    }

    private fun navigateToDetailPesanan(productId: Int) {
        val intent = Intent(this, DetailPesananActivity::class.java).apply {
            putExtra("PRODUCT_ID", productId)
        }
        startActivity(intent)
    }
}