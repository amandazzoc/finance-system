package com.fatec.finance_system.db

import org.flywaydb.core.Flyway
import org.jetbrains.exposed.sql.Database

object DatabaseFactory {
    fun init() {
        val dbUrl = System.getenv("DB_URL") ?: "jdbc:postgresql://localhost:5432/finance_db"
        val dbUser = System.getenv("DB_USER") ?: "postgres"
        val dbPassword = System.getenv("DB_PASSWORD") ?: "root"

        println("Conectando ao banco: $dbUrl com o usuário: $dbUser")

        try {
            val flyway = Flyway.configure()
                .dataSource(dbUrl, dbUser, dbPassword)
                .locations("classpath:com/fatec/finance_system/db/migration")
                .baselineOnMigrate(true)
                .load()

            flyway.migrate()

            Database.connect(
                url = dbUrl,
                driver = "org.postgresql.Driver",
                user = dbUser,
                password = dbPassword
            )
        } catch (e: Exception) {
            println("Erro na conexão: ${e.message}")
            throw e
        }
    }
}