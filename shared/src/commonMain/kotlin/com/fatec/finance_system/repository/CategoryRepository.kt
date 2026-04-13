package com.fatec.finance_system.repository

import com.fatec.finance_system.models.Category

interface CategoryRepository {
    suspend fun getAll(): List<Category>
    suspend fun getById(id: Int): Category?
    suspend fun create(category: Category): Category
    suspend fun update(id: Int, category: Category): Boolean
    suspend fun delete(id: Int): Boolean
}