package com.uas.docar.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.uas.docar.data.model.Product // Model data untuk produk
import com.uas.docar.databinding.FragmentHomeBinding // View Binding
import com.uas.docar.ui.adapter.ProductAdapter // Adapter untuk rekomendasi
import com.uas.docar.ui.order.food.DetailPesananActivity // Target setelah klik item rekomendasi
import com.uas.docar.ui.order.ride.OrderConfirmationActivity // Target untuk tombol 'Antar Jemput'
import com.uas.docar.ui.order.food.SearchFoodActivity // Pastikan ini ada
import com.uas.docar.ui.order.ride.SearchInputActivity

class HomeFragment : Fragment() {

    // Inisialisasi View Binding
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Setup RecyclerView Rekomendasi
        setupRecommendedRecyclerView()

        // 2. Setup Listener Tombol Layanan
        setupServiceButtons()
    }

    private fun setupRecommendedRecyclerView() {
        // Data Dummy Sementara untuk Rekomendasi Produk Makanan
        val productList = listOf(
            Product(1, "Bakso Bakar Goreng", "Rp 15.000", 4.7f),
            Product(2, "Mie Ayam Uenak", "Rp 20.000", 4.8f),
            Product(3, "Kari Seafood", "Rp 35.000", 4.5f),
            Product(4, "Nasi Goreng Cihuy", "Rp 18.000", 4.9f)
        )

        // Adapter menerima data dan lambda function untuk klik item
        val adapter = ProductAdapter(productList) { product ->
            // Aksi klik: Pindah ke Detail Pesanan Makanan
            navigateToDetailPesanan(product.id)
        }

        // Setup RecyclerView (Horizontal)
        binding.rvRecomended.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.rvRecomended.adapter = adapter
    }

    private fun navigateToDetailPesanan(productId: Int) {
        val intent = Intent(requireContext(), DetailPesananActivity::class.java).apply {
            putExtra("PRODUCT_ID", productId)
        }
        startActivity(intent)
    }

    // Di dalam HomeFragment.kt, perbarui fungsi setupServiceButtons()

    private fun setupServiceButtons() {
        // 1. Tombol Antar Jemput (Ride)
        binding.btnRide.setOnClickListener {
            // Ganti OrderConfirmationActivity ke SearchInputActivity
            val intent = Intent(requireContext(), SearchInputActivity::class.java)
            startActivity(intent)
        }

        // 2. Tombol Makanan (Food) - Tetap ke SearchFoodActivity
        binding.btnFood.setOnClickListener {
            val intent = Intent(requireContext(), SearchFoodActivity::class.java)
            startActivity(intent)
        }

        // 3. Search Bar (Asumsi mengarah ke Search Input)
        binding.etSearch.setOnClickListener {
            val intent = Intent(requireContext(), SearchInputActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}