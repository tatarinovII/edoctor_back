package com.tatarinov.features.register

import com.tatarinov.database.tokens.TokenDTO
import com.tatarinov.database.tokens.Tokens
import com.tatarinov.database.users.UserDTO
import com.tatarinov.database.users.Users
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import java.util.UUID

class RegisterController(private val call: ApplicationCall) {

    suspend fun registerUser() {

        val registerReceiveRemote = call.receive<RegisterReceiveRemote>()

        val user = Users.fetchUser(registerReceiveRemote.login)

        if (user != null) {
            call.respond(HttpStatusCode.Conflict, "User already exists")
        } else {
            val token = UUID.randomUUID().toString()

            Users.insert(
                UserDTO(
                    login = registerReceiveRemote.login,
                    password = registerReceiveRemote.password,
                    email = registerReceiveRemote.email,
                    username = ""
                )
            )

            Tokens.insert(
                TokenDTO(
                    id = UUID.randomUUID().toString(), token = token,
                    login = registerReceiveRemote.login
                )
            )

            call.respond(RegisterResponseRemote(token = token))
        }


    }
}