package com.fatec.finance_system.db.migration

import com.fatec.finance_system.db.Categories
import com.fatec.finance_system.db.Transactions
import org.flywaydb.core.api.migration.BaseJavaMigration
import org.flywaydb.core.api.migration.Context
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.transactions.transaction

class V2__Seed_Data : BaseJavaMigration() {

    override fun migrate(context: Context?) {
        val connection = context?.connection ?: return
        val database = Database.connect({ FlywayConnection(connection) })

        transaction(database) {
            seedCategoriesAndTransactions()
        }
    }

    private fun seedCategoriesAndTransactions() {
        data class CategorySeed(val name: String, val type: String)

        val categories = listOf(
            CategorySeed("Salário", "INCOME"),
            CategorySeed("Alimentação", "EXPENSE"),
            CategorySeed("Transporte", "EXPENSE"),
            CategorySeed("Lazer", "EXPENSE")
        )

        categories.forEach { cat ->
            // Insere a categoria e recupera o ID gerado
            val catId = Categories.insert {
                it[name] = cat.name
                it[type] = cat.type
            } get Categories.id

            // Insere transações de exemplo baseadas na categoria
            when (cat.name) {
                "Salário" -> {
                    insertTransaction(catId.value, "Salário Mensal", 5000.00)
                    insertTransaction(catId.value, "Bônus de Projeto", 1200.00)
                }
                "Alimentação" -> {
                    insertTransaction(catId.value, "Compra do Mês - Supermercado", 650.00)
                    insertTransaction(catId.value, "Almoço Restaurante", 45.90)
                }
                "Transporte" -> {
                    insertTransaction(catId.value, "Abastecimento Posto", 200.00)
                    insertTransaction(catId.value, "Uber", 32.50)
                }
                "Lazer" -> {
                    insertTransaction(catId.value, "Ingresso Cinema", 50.00)
                }
            }
        }
    }

    private fun insertTransaction(catId: Int, description: String, amount: Double) {
        Transactions.insert {
            it[categoryId] = catId
            it[this.description] = description
            it[this.amount] = amount
        }
    }
}