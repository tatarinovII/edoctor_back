package com.tatarinov.features.register

import com.tatarinov.database.users.UserDTO
import com.tatarinov.database.users.Users
import com.tatarinov.utils.JwtConfig
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import org.mindrot.jbcrypt.BCrypt

class RegisterController(private val call: ApplicationCall) {

    suspend fun registerUser() {

        val receive = call.receive<RegisterReceiveRemote>()

        val user = Users.fetchUserByEmail(receive.email)

        if (user != null) {
            call.respond(HttpStatusCode.Conflict, "User with this email already exists")
        } else {
            val token = JwtConfig.generateToken(receive.email)
            val hashedPassword = if (receive.password != null) BCrypt.hashpw(receive.password, BCrypt.gensalt()) else ""
            Users.insert(
                UserDTO(
                    email = receive.email,
                    password = hashedPassword,
                    firstName = receive.firstName,
                    lastName = receive.lastName,
                    dateOfBirth = receive.dateOfBirth,
                    accountType = receive.accountType
                )
            )
            call.respond(RegisterResponseRemote(token = token))
        }


    }
}