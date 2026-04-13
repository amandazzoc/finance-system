package com.fatec.finance_system.models

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: Int? = null,
    val name: String,
    val type: String // "INCOME" ou "EXPENSE"
)