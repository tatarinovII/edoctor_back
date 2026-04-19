package com.tatarinov.database.users

data class UserDTO(
    val email: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val dateOfBirth: String,
    val accountType: String
)