package com.uas.docar.ui.order.food

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.uas.docar.databinding.FragmentPaymentMethodBinding

class PaymentMethodFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentPaymentMethodBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentMethodBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Logika saat memilih opsi (Contoh: Menampilkan Toast dan menutup)
        binding.rgEWallet.setOnCheckedChangeListener { _, checkedId ->
            val selectedMethod = when (checkedId) {
                binding.rbDocarPay.id -> "DoCar Pay"
                binding.rbDana.id -> "Dana"
                else -> ""
            }
            if (selectedMethod.isNotEmpty()) {
                // TODO: Simpan pilihan ke Activity/ViewModel
                dismiss() // Tutup Bottom Sheet
            }
        }

        binding.rbCash.setOnClickListener {
            // TODO: Simpan pilihan 'Cash' ke Activity/ViewModel
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "PaymentMethodFragment"
    }
}