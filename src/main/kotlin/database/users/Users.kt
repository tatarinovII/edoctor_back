package com.tatarinov.database.users

import org.jetbrains.exposed.v1.core.Table
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.select
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

object Users : Table("users") {
    private val login = varchar("login", 25)
    private val password = varchar("password", 25)
    private val username = varchar("username", 25)
    private val email = varchar("email", 25)

    fun insert(userDTO: UserDTO) {
        transaction {
            Users.insert {
                it[login] = userDTO.login
                it[password] = userDTO.password
                it[username] = userDTO.username
                it[email] = userDTO.email
            }
        }
    }

    fun fetchUser(login: String): UserDTO? {
        return transaction {
            val userModel = Users.selectAll().where(Users.login eq login).singleOrNull()
            if (userModel != null) {
                UserDTO(
                    login = userModel[Users.login],
                    password = userModel[password],
                    username = userModel[username],
                    email = userModel[email]
                )
            } else null
        }
    }
}