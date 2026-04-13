package com.fatec.finance_system.db

import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.ReferenceOption

object Categories : IntIdTable("categories") {
    val name = varchar("name", 255)
    val type = varchar("type", 50)
}

object Transactions : IntIdTable("transactions") {
    val description = varchar("description", 255)
    val amount = double("amount")
    val categoryId = reference("category_id", Categories, onDelete = ReferenceOption.CASCADE)
}