package com.tatarinov.features.login

import com.tatarinov.database.users.Users
import com.tatarinov.utils.JwtConfig
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.ApplicationCall
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import org.mindrot.jbcrypt.BCrypt

class LoginController(private val call: ApplicationCall) {

    suspend fun loginUser() {
        val receive = call.receive<LoginReceiveRemote>()

        val user = Users.fetchUserByEmail(receive.email)

        if (user == null) {
            call.respond(HttpStatusCode.BadRequest, "User not found")
        } else if (!BCrypt.checkpw(receive.password, user.password)) {
            call.respond(HttpStatusCode.BadRequest, "Invalid password")
        } else {
            val token = JwtConfig.generateToken(receive.email)
            call.respond(LoginResponseRemote(token))
        }
    }
}