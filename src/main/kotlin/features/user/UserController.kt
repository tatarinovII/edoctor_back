package com.tatarinov.features.user

import com.tatarinov.database.users.Users
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*

class UserController(
    private val call: ApplicationCall
) {

    suspend fun getUserData() {

        val principal = call.principal<JWTPrincipal>()
        val email = principal!!.payload.getClaim("email").asString()

        val user = Users.fetchUserByEmail(email)

        if (user == null) {
            call.respond(HttpStatusCode.NotFound, "User not found")
            return
        }

        call.respond(
            UserResponse(
                email = user.email, firstName = user.firstName, lastName = user.lastName, dateOfBirth = user.dateOfBirth
            )
        )
    }
}