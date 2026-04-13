package com.fatec.finance_system.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val id: Int? = null,
    val description: String,
    val amount: Double,
    @SerialName("category_id")
    val categoryId: Int
)