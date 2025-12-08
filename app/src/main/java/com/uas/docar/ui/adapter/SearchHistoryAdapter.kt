package com.uas.docar.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.uas.docar.databinding.ItemSearchHistoryBinding

// Definisikan tipe fungsi untuk onClickListener
typealias OnLocationClickListener = (String) -> Unit

class SearchHistoryAdapter(
    private val historyList: List<String>,
    private val onItemClick: OnLocationClickListener
) : RecyclerView.Adapter<SearchHistoryAdapter.SearchHistoryViewHolder>() {

    inner class SearchHistoryViewHolder(private val binding: ItemSearchHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(location: String) {
            // *** KOREKSI DI SINI: Ganti tvLocation menjadi tvHistoryLocation ***
            binding.tvHistoryLocation.text = location

            // Listener untuk item
            binding.root.setOnClickListener {
                onItemClick(location)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SearchHistoryViewHolder {
        val binding = ItemSearchHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SearchHistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SearchHistoryViewHolder, position: Int) {
        holder.bind(historyList[position])
    }

    override fun getItemCount(): Int = historyList.size
}