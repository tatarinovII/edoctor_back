package com.tatarinov.features.register

import kotlinx.serialization.Serializable

@Serializable
data class RegisterReceiveRemote(
    val email: String,
    val password: String?,
    val firstName: String,
    val lastName: String,
    val dateOfBirth: String,
    val accountType: String
)

@Serializable
data class RegisterResponseRemote(
    val token: String
)