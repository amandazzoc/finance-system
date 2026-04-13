package com.fatec.finance_system.repository

import com.fatec.finance_system.models.Transaction

interface TransactionRepository {
    suspend fun getAll(): List<Transaction>
    suspend fun getById(id: Int): Transaction?
    suspend fun create(transaction: Transaction): Transaction
    suspend fun update(id: Int, transaction: Transaction): Boolean
    suspend fun delete(id: Int): Boolean
}