package com.tatarinov.features.login

import com.tatarinov.database.tokens.TokenDTO
import com.tatarinov.database.tokens.Tokens
import com.tatarinov.database.users.Users
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.ApplicationCall
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import java.util.UUID

class LoginController(private val call: ApplicationCall) {

    suspend fun loginUser() {
        val receiveRemote = call.receive<LoginReceiveRemote>()

        val userDto = Users.fetchUser(receiveRemote.login)

        if (userDto == null) {
            call.respond(HttpStatusCode.BadRequest, "User not found")
        } else {
            if (userDto.password == receiveRemote.password) {
                val token = UUID.randomUUID().toString()
                Tokens.insert(
                    TokenDTO(
                        id = UUID.randomUUID().toString(),
                        login = receiveRemote.login,
                        token = token
                    )
                )
                call.respond(LoginResponseRemote(token))
            } else {
                call.respond(HttpStatusCode.BadRequest, "Invalid password")
            }
        }
    }
}