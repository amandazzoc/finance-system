package com.fatec.finance_system.routes

import com.fatec.finance_system.models.Transaction
import com.fatec.finance_system.repository.CategoryRepository
import com.fatec.finance_system.repository.TransactionRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route

fun Route.transactionRoutes(
    transactionRepository: TransactionRepository,
    categoryRepository: CategoryRepository
) {
    route("/transactions") {
        // GET
        get {
            call.respond(transactionRepository.getAll())
        }

        // POST
        post {
            val transaction = call.receive<Transaction>()

            if (transaction.categoryId <= 0) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "category_id must be greater than 0")
                )
            }

            if (categoryRepository.getById(transaction.categoryId) == null) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "category_id does not exist")
                )
            }

            val created = transactionRepository.create(transaction)
            call.respond(HttpStatusCode.Created, created)
        }

        // PUT
        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest)
            val transaction = call.receive<Transaction>()

            if (transactionRepository.getById(id) == null) {
                return@put call.respond(HttpStatusCode.NotFound)
            }

            if (transaction.categoryId <= 0) {
                return@put call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "category_id must be greater than 0")
                )
            }

            if (categoryRepository.getById(transaction.categoryId) == null) {
                return@put call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "category_id does not exist")
                )
            }

            val updated = transactionRepository.update(id, transaction)
            if (updated) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
        }

        // DELETE
        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            val deleted = transactionRepository.delete(id)
            if (deleted) call.respond(HttpStatusCode.NoContent) else call.respond(HttpStatusCode.NotFound)
        }
    }
}