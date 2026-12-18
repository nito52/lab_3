package com.example.lab_3.data

import com.example.lab_3.model.Product

object ProductCatalog {

    val products: List<Product> = listOf(
        Product(
            id = 1,
            name = "Ноутбук",
            price = 50_000,
            description = "Лёгкий ноутбук для учёбы и работы, 16 ГБ памяти, SSD 512 ГБ."
        ),
        Product(
            id = 2,
            name = "Смартфон",
            price = 30_000,
            description = "Смартфон с ярким AMOLED-экраном и хорошей камерой."
        ),
        Product(
            id = 3,
            name = "Наушники",
            price = 5_000,
            description = "Беспроводные наушники с шумоподавлением и долгой автономностью."
        ),
        Product(
            id = 4,
            name = "Планшет",
            price = 22_000,
            description = "Планшет с 11-дюймовым экраном для чтения и просмотра видео."
        )
    )

    fun findById(id: Int): Product? = products.find { it.id == id }
}
