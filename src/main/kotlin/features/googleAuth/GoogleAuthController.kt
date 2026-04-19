package com.tatarinov.features.googleAuth

import com.tatarinov.database.users.Users
import com.tatarinov.utils.JwtConfig
import com.tatarinov.utils.verifyGoogleToken
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*

class GoogleAuthController(
    private val call: ApplicationCall
) {
    suspend fun authenticate() {
        val receive = call.receive<GoogleAuthReceive>()
        val payload = verifyGoogleToken(receive.idToken)

        if (payload == null) {
            call.respond(HttpStatusCode.Unauthorized, "Invalid Google token")
            return
        }

        val email = payload.email

        val user = Users.fetchUserByEmail(email)

        val token = JwtConfig.generateToken(email)
        if (user == null) call.respond(GoogleAuthResponse(null, false))
        else call.respond(GoogleAuthResponse(token, true))

    }
}