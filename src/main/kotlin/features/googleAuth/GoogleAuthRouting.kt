package com.tatarinov.features.googleAuth

import io.ktor.server.application.Application
import io.ktor.server.routing.post
import io.ktor.server.routing.routing

fun Application.configureGoogleAuthRouting() {
    routing {
        post("/login/google") {
            val googleAuthController = GoogleAuthController(call)
            googleAuthController.authenticate()
        }
    }
}