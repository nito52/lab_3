package com.example.lab_3.model

import java.util.Locale

data class Product(
    val id: Int,
    val name: String,
    val price: Int,
    val description: String
)
fun Int.toRubles(): String =
    String.format(Locale.US, "%,d", this).replace(',', ' ') + " ₽"
