package com.fatec.finance_system.db

import com.fatec.finance_system.models.Category
import com.fatec.finance_system.repository.CategoryRepository
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.update

class ExposedCategoryRepository : CategoryRepository {

    private fun ResultRow.toCategory() = Category(
        id = this[Categories.id].value,
        name = this[Categories.name],
        type = this[Categories.type]
    )

    override suspend fun getAll(): List<Category> = newSuspendedTransaction {
        Categories.selectAll().map { it.toCategory() }
    }

    override suspend fun getById(id: Int): Category? = newSuspendedTransaction {
        Categories.selectAll()
            .where { Categories.id eq id }
            .map { it.toCategory() }
            .singleOrNull()
    }

    override suspend fun create(category: Category): Category = newSuspendedTransaction {
        val insertStatement = Categories.insert {
            it[name] = category.name
            it[type] = category.type
        }
        insertStatement.resultedValues!!.first().toCategory()
    }

    override suspend fun update(id: Int, category: Category): Boolean = newSuspendedTransaction {
        val updatedRows = Categories.update({ Categories.id eq id }) {
            it[name] = category.name
            it[type] = category.type
        }
        updatedRows > 0
    }

    // Retorna Boolean para indicar se a exclusão teve sucesso
    override suspend fun delete(id: Int): Boolean = newSuspendedTransaction {
        val deletedRows = Categories.deleteWhere { Categories.id eq id }
        deletedRows > 0
    }
}