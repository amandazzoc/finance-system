package com.fatec.finance_system.routes

import com.fatec.finance_system.models.Category
import com.fatec.finance_system.repository.CategoryRepository
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route

fun Route.categoryRoutes(repository: CategoryRepository) {
    route("/categories") {
        // GET
        get {
            call.respond(repository.getAll())
        }

        // POST
        post {
            val category = call.receive<Category>()
            val created = repository.create(category)
            call.respond(HttpStatusCode.Created, created)
        }

        // PUT
        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@put call.respond(HttpStatusCode.BadRequest)
            val category = call.receive<Category>()
            val updated = repository.update(id, category)
            if (updated) call.respond(HttpStatusCode.OK) else call.respond(HttpStatusCode.NotFound)
        }

        // DELETE
        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            val deleted = repository.delete(id)
            if (deleted) call.respond(HttpStatusCode.NoContent) else call.respond(HttpStatusCode.NotFound)
        }
    }
}