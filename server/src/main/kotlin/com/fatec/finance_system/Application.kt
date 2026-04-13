package com.fatec.finance_system

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.response.*
import io.ktor.server.routing.*
import com.fatec.finance_system.db.DatabaseFactory
import com.fatec.finance_system.db.ExposedCategoryRepository
import com.fatec.finance_system.db.ExposedTransactionRepository
import com.fatec.finance_system.routes.categoryRoutes
import com.fatec.finance_system.routes.transactionRoutes
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.plugins.swagger.*
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import com.fatec.finance_system.SERVER_PORT

fun main() {
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module(testing: Boolean = false) {
    install(ContentNegotiation) { json() }

    install(CORS) {
        allowHost("localhost:8080", schemes = listOf("http"))
        allowHost("127.0.0.1:8080", schemes = listOf("http"))
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowMethod(HttpMethod.Options)
        allowHeader(HttpHeaders.ContentType)
        allowHeader(HttpHeaders.Authorization)
    }

    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respond(
                HttpStatusCode.InternalServerError,
                mapOf("error" to (cause.message ?: "Erro interno"))
            )
        }
    }

    if (!testing) {
        DatabaseFactory.init()
    }

    routing {
        get("/") { call.respondText("Serviço Ktor ativo.") }
        get("/health") { call.respondText("OK") }

        if (!testing) {
            val transactionRepository = ExposedTransactionRepository()
            val categoryRepository = ExposedCategoryRepository()

            swaggerUI(path = "swagger", swaggerFile = "openapi/documentation.yaml")
            transactionRoutes(transactionRepository, categoryRepository)
            categoryRoutes(categoryRepository)
        }
    }
}
