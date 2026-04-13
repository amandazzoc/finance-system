package com.fatec.finance_system.db

import com.fatec.finance_system.models.Transaction
import com.fatec.finance_system.repository.TransactionRepository
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import org.jetbrains.exposed.sql.update

class ExposedTransactionRepository : TransactionRepository {

    private fun ResultRow.toTransaction() = Transaction(
        id = this[Transactions.id].value,
        description = this[Transactions.description],
        amount = this[Transactions.amount],
        categoryId = this[Transactions.categoryId].value
    )

    override suspend fun getAll(): List<Transaction> = newSuspendedTransaction {
        Transactions.selectAll().map { it.toTransaction() }
    }

    override suspend fun getById(id: Int): Transaction? = newSuspendedTransaction {
        Transactions.selectAll()
            .where { Transactions.id eq id }
            .map { it.toTransaction() }
            .singleOrNull()
    }

    override suspend fun create(transaction: Transaction): Transaction = newSuspendedTransaction {
        val insertStatement = Transactions.insert {
            it[description] = transaction.description
            it[amount] = transaction.amount
            it[categoryId] = transaction.categoryId
        }
        insertStatement.resultedValues!!.first().toTransaction()
    }

    override suspend fun update(id: Int, transaction: Transaction): Boolean = newSuspendedTransaction {
        val updatedRows = Transactions.update({ Transactions.id eq id }) {
            it[description] = transaction.description
            it[amount] = transaction.amount
            it[categoryId] = transaction.categoryId
        }
        updatedRows > 0
    }

    override suspend fun delete(id: Int): Boolean = newSuspendedTransaction {
        val deletedRows = Transactions.deleteWhere { Transactions.id eq id }
        deletedRows > 0
    }
}