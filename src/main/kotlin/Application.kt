package com.tatarinov

import com.tatarinov.database.users.Users
import com.tatarinov.features.googleAuth.configureGoogleAuthRouting
import com.tatarinov.features.login.configureLoginRouting
import com.tatarinov.features.register.configureRegisterRouting
import com.tatarinov.features.user.configureUserRouting
import com.tatarinov.plugins.configureSerialization
import com.tatarinov.utils.JwtConfig
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

fun main() {

    Database.connect(
        url = System.getenv("DB_URL") ?: throw IllegalArgumentException("DB_URL not set"),
        driver = "org.postgresql.Driver",
        user = System.getenv("DB_USER") ?: throw IllegalArgumentException("DB_USER not set")
    )

    transaction {
        SchemaUtils.createMissingTablesAndColumns(Users)
    }

    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module).start(wait = true)
}

fun Application.module() {
    JwtConfig.configureAuth(this)
    configureRouting()
    configureSerialization()
    configureRegisterRouting()
    configureLoginRouting()
    configureGoogleAuthRouting()
    configureUserRouting()
}
