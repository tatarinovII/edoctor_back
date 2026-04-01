package com.tatarinov.database.tokens

import org.jetbrains.exposed.v1.core.Column
import org.jetbrains.exposed.v1.core.Table
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

object Tokens : Table("tokens") {

    private val id: Column<String> = varchar("id", 50)
    private val login: Column<String> = varchar("login", 25)
    private val token: Column<String> = varchar("token", 50)

    fun insert(tokenDTO: TokenDTO) {
        transaction {
            Tokens.insert {
                it[id] = tokenDTO.id
                it[token] = tokenDTO.token
                it[login] = tokenDTO.login
            }
        }
    }
}