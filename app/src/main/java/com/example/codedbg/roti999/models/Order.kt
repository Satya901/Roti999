package com.example.codedbg.roti999.models

data class Order(
    var id: String = "",
    var userId: String = "",
    var prathaId: String = "",
    var prathaName: String = "",
    var quantity: Int = 1,
    var address: String = "",
    var totalPrice: Double = 0.0,
    var timestamp: Long = System.currentTimeMillis()
)