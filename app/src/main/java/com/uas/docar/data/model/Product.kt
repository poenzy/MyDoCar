package com.uas.docar.data.model

data class Product(
    val id: Int,
    val name: String,
    val price: String, // Simpan harga sebagai String untuk tampilan
    val rating: Float
)