package com.tatarinov

import com.tatarinov.features.login.configureLoginRouting
import com.tatarinov.features.register.configureRegisterRouting
import com.tatarinov.plugins.configureSerialization
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import org.jetbrains.exposed.v1.jdbc.Database

fun main() {

    Database.connect("jdbc:postgresql://localhost:5432/edoctor", driver = "org.postgresql.Driver",
        user = "ilyatatarinov")

    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    configureRouting()
    configureSerialization()
    configureRegisterRouting()
    configureLoginRouting()
}
